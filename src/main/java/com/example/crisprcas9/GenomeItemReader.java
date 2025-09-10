package com.example.crisprcas9;

import org.springframework.batch.item.ItemReader;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * ItemReader: The Guide RNA (gRNA)
 * This component reads chunks of the conceptual "genome" and is "guided" by a target sequence.
 */
class GenomeItemReader implements ItemReader<DnaSequence> {
    // A simple conceptual "genome" string to read from
    private final String genome;
    private final String targetSequence;
    private final AtomicInteger pointer = new AtomicInteger(0);

    public GenomeItemReader(String targetSequence, String genome) {
        this.targetSequence = targetSequence;
        this.genome = genome;
        System.out.println("Guide RNA initialized. Target sequence: " + targetSequence);
    }

    @Override
    public DnaSequence read() {
        if (pointer.get() >= genome.length()) {
            return null; // End the job
        }

        // Search for the target sequence from the current pointer position
        int startIndex = genome.indexOf(targetSequence, pointer.get());
        if (startIndex == -1) {
            System.out.println("Target sequence not found. Job finished.");
            pointer.set(genome.length()); // Ensure the job ends
            return null;
        }

        // Found the target. Return the DNA sequence chunk containing the target.
        // We return the target itself for simplicity.
        pointer.set(startIndex + targetSequence.length());
        System.out.printf("Guide RNA found target at location %d. Passing to Cas9.\n", startIndex);
        return new DnaSequence(targetSequence, startIndex);
    }
}