package com.duoc.batch_demo.config;

import com.duoc.batch_demo.model.Transaccion;
import com.duoc.batch_demo.processor.TransaccionItemProcessor;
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
public class TransaccionesJobConfig {

    @Bean
    public FlatFileItemReader<Transaccion> transaccionesReader() {
        Resource resource = new ClassPathResource("data/transacciones.csv");
        String delimitadorDetectado = detectarDelimitador(resource);

        return new FlatFileItemReaderBuilder<Transaccion>()
                .name("transaccionesReader")
                .resource(resource)
                .delimited()
                .delimiter(delimitadorDetectado)
                .names("id", "fecha", "monto", "tipo")
                .linesToSkip(1) // se salta la cabecera del csv
                .targetType(Transaccion.class)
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
    public JdbcBatchItemWriter<Transaccion> transaccionesWriter(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Transaccion>()
                .sql("INSERT INTO transacciones_procesadas (id, fecha, monto, tipo, estado) VALUES (:id, :fecha, :monto, :tipo, :estado)")
                .dataSource(dataSource)
                .beanMapped()
                .build();
    }

    @Bean
    public Step transaccionesStep(JobRepository jobRepository, JdbcTransactionManager transactionManager, DataSource dataSource) {
        return new StepBuilder("transaccionesStep", jobRepository)
                .<Transaccion, Transaccion>chunk(5, transactionManager)
                .reader(transaccionesReader())
                .processor(new TransaccionItemProcessor())
                .writer(transaccionesWriter(dataSource))
                .faultTolerant()
                .skip(Exception.class)
                .skipLimit(10) // ignora filas danadas en el csv
                .build();
    }

    @Bean
    public Job transaccionesJob(JobRepository jobRepository, Step transaccionesStep) {
        return new JobBuilder("transaccionesJob", jobRepository)
                .start(transaccionesStep)
                .build();
    }
}