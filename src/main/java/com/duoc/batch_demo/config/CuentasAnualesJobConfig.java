package com.duoc.batch_demo.config;

import com.duoc.batch_demo.model.CuentaAnual;
import com.duoc.batch_demo.processor.CuentaAnualItemProcessor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.support.JdbcTransactionManager;

import javax.sql.DataSource;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@Configuration
public class CuentasAnualesJobConfig {

    @Bean
    public FlatFileItemReader<CuentaAnual> cuentasAnualesReader() {
        Resource resource = new ClassPathResource("data/cuentas_anuales.csv");
        String delimitadorDetectado = detectarDelimitador(resource);

        return new FlatFileItemReaderBuilder<CuentaAnual>()
                .name("cuentasAnualesReader")
                .resource(resource)
                .delimited()
                .delimiter(delimitadorDetectado)
                .names("cuentaId", "fecha", "transaccion", "monto", "descripcion")
                .linesToSkip(1)
                .targetType(CuentaAnual.class)
                .build();
    }

    private String detectarDelimitador(Resource resource) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String primeraLinea = br.readLine();
            if (primeraLinea != null) {
                if (primeraLinea.contains(";")) return ";";
                if (primeraLinea.contains("\t")) return "\t";
                if (primeraLinea.contains("|")) return "|";
                if (primeraLinea.contains(".")) return ".";
            }
            } catch (Exception e) {
                    // aqui si no se puede leer, usara el delimitador por defecto
        }
        return ","; // por defecto sera una coma
    }

    @Bean
    public JdbcBatchItemWriter<CuentaAnual> cuentasAnualesWriter(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<CuentaAnual>()
                .sql("INSERT INTO cuentas_anuales_procesadas (cuenta_id, fecha, transaccion, monto, descripcion) VALUES (:cuentaId, :fecha, :transaccion, :monto, :descripcion)")
                .dataSource(dataSource)
                .beanMapped()
                .build();
    }

    @Bean
    public Step cuentasAnualesStep(JobRepository jobRepository, JdbcTransactionManager transactionManager, DataSource dataSource) {
        return new StepBuilder("cuentasAnualesStep", jobRepository)
                .<CuentaAnual, CuentaAnual>chunk(5, transactionManager)
                .reader(cuentasAnualesReader())
                .processor(new CuentaAnualItemProcessor())
                .writer(cuentasAnualesWriter(dataSource))
                .build();
    }

    @Bean
    public Job cuentasAnualesJob(JobRepository jobRepository, Step cuentasAnualesStep) {
        return new JobBuilder("cuentasAnualesJob", jobRepository)
                .start(cuentasAnualesStep)
                .build();
    }
}