package com.profmcdan.demo.config;

import com.profmcdan.demo.model.Publisher;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.ChunkOrientedStepBuilder;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;


@Configuration
public class BatchConfig {
    private final EntityManagerFactory entityManagerFactory;

    public BatchConfig(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
    }

    @Bean
    public FlatFileItemReader<Publisher> reader(){
        return new FlatFileItemReaderBuilder<Publisher>()
                .name("bookItemReader")
                .resource(new ClassPathResource("publisher.csv"))
                .delimited()
                .names(new String[]{"name", "address"})
                .fieldSetMapper(new BeanWrapperFieldSetMapper<>() {{
                    setTargetType(Publisher.class);
                }}).linesToSkip(1)
                .build();
    }

    @Bean
    public ItemProcessor<Publisher, Publisher> processor() {
        return publisher -> {
            publisher.setAddress(publisher.getAddress().toUpperCase());
            publisher.setName(publisher.getName().toUpperCase());
            return publisher;
        };
    }

    @Bean
    public JpaItemWriter<Publisher> writer() {
        JpaItemWriter<Publisher> writer = new JpaItemWriter<>(entityManagerFactory);
        writer.setEntityManagerFactory(entityManagerFactory);
        return writer;
    }

//    @Bean
//    public Step step1(JobRepository jobRepository,
//                      PlatformTransactionManager transactionManager,
//                      ItemReader<Publisher> reader,
//                      ItemProcessor<Publisher, Publisher> processor,
//                      ItemWriter<Publisher> writer) {
//
//        return new ChunkOrientedStepBuilder<Publisher, Publisher>(
//                "step1",
//                jobRepository,
//                transactionManager,
//                10      // chunk size
//        )
//                .reader(reader)
//                .processor(processor)
//                .writer(writer)
//                .build();
//    }
}

