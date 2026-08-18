package com.duoc.batch_demo;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BatchDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BatchDemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner runJobs(
            JobLauncher jobLauncher,
            Job transaccionesJob,
            Job interesesJob,
            Job cuentasAnualesJob
    ) {
        return args -> {
            System.out.println(">>> INICIANDO PROCESOS BATCH <<<");

            jobLauncher.run(transaccionesJob, new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters());
            jobLauncher.run(interesesJob, new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters());
            jobLauncher.run(cuentasAnualesJob, new JobParametersBuilder().addLong("time", System.currentTimeMillis()).toJobParameters());

            System.out.println(">>> PROCESOS FINALIZADOS CON EXITO <<<");
        };
    }
}