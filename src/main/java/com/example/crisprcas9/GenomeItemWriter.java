package com.example.crisprcas9;

import org.springframework.batch.item.ItemWriter;

import java.util.LinkedList;
import java.util.List;

/**
 * ItemWriter: The Cellular Repair Mechanism
 * This component takes the edited DNA and "writes" it back into the genome.
 */
class GenomeItemWriter implements ItemWriter<EditedDnaSequence> {
    private final List<String> genomeState = new LinkedList<>();

    public GenomeItemWriter() {
        // Initialize with a simple representation of the genome
        for (char c : "GATTACAAGATCGATTACGGACATTAGATC".toCharArray()) {
            genomeState.add(String.valueOf(c));
        }
    }

    @Override
    public void write(List<? extends EditedDnaSequence> editedDnaSequences) {
        System.out.println("Cellular repair mechanism is starting to write edits...");
        for (EditedDnaSequence editedDna : editedDnaSequences) {
            long start = editedDna.location();
            long end = start + editedDna.originalSequence().length();

            // Simulate the repair process by modifying the in-memory genome
            // This is a simplified representation of DNA repair
            for (long i = start; i < end; i++) {
                if (i < genomeState.size()) {
                    genomeState.set((int) i, "[EDITED]");
                }
            }
            if (editedDna.action() == EditAction.KNOCK_IN) {
                // For simplicity, we just print the insertion
                System.out.printf("Inserted '%s' at location %d.\n", editedDna.editedSequence(), editedDna.location());
            }

            System.out.printf("Repair complete at location %d. Final state is conceptual.\n", editedDna.location());
        }
        System.out.println("Cellular repair complete for this chunk.");
    }
}