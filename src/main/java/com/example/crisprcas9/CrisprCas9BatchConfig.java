package com.example.crisprcas9;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.configuration.annotation.JobBuilderFactory;
import org.springframework.batch.core.configuration.annotation.StepBuilderFactory;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Represents a segment of DNA with its sequence and location.
 */
record DnaSequence(String sequence, long location) {}

/**
 * Represents a processed DNA sequence after the editing action.
 */
record EditedDnaSequence(long location, String originalSequence, String editedSequence, EditAction action) {}

/**
 * Defines the type of gene-editing action.
 */
enum EditAction {
    KNOCK_OUT,    // Simulates deleting a gene or sequence
    KNOCK_IN      // Simulates inserting a new gene or sequence
}

/**
 * Main Job Configuration for the CRISPR-Cas9 batch process.
 * This class defines the overall job and its single step.
 */
@Configuration
@EnableBatchProcessing
class CrisprCas9BatchConfig {

    @Autowired
    private JobBuilderFactory jobBuilderFactory;

    @Autowired
    private StepBuilderFactory stepBuilderFactory;

    // Defines the entire CRISPR-Cas9 job
    @Bean
    public Job crisprCas9Job(Step geneEditingStep) {
        return jobBuilderFactory.get("crisprCas9Job")
                .start(geneEditingStep)
                .build();
    }

    // A single step representing the gene-editing process.
    // This step combines the reader, processor, and writer.
    @Bean
    public Step geneEditingStep(
        ItemReader<DnaSequence> reader,
        ItemProcessor<DnaSequence, EditedDnaSequence> processor,
        ItemWriter<EditedDnaSequence> writer
    ) {
        return stepBuilderFactory.get("geneEditingStep")
                .<DnaSequence, EditedDnaSequence>chunk(10) // Process 10 base pairs at a time
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    @Bean
    public ItemReader<DnaSequence> genomeItemReader() {
        return new GenomeItemReader("GATC", "GATTACAAGATCGATTACGGACATTAGATC");
    }

    @Bean
    public ItemProcessor<DnaSequence, EditedDnaSequence> dnaSequenceProcessor() {
        return new DnaSequenceProcessor(EditAction.KNOCK_IN, "GCTACGC");
    }

    @Bean
    public ItemWriter<EditedDnaSequence> genomeItemWriter() {
        return new GenomeItemWriter();
    }
}