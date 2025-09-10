package com.example.crisprcas9;

import org.springframework.batch.item.ItemProcessor;

/**
 * ItemProcessor: The Cas9 Protein
 * This component acts as the molecular scissors, performing the specified edit action.
 */
class DnaSequenceProcessor implements ItemProcessor<DnaSequence, EditedDnaSequence> {
    private final EditAction editAction;
    private final String newSequence;

    public DnaSequenceProcessor(EditAction editAction, String newSequence) {
        this.editAction = editAction;
        this.newSequence = newSequence;
        System.out.println("Cas9 Protein initialized. Edit action: " + editAction);
    }

    @Override
    public EditedDnaSequence process(DnaSequence dna) {
        System.out.printf("Cas9 is processing sequence '%s' at location %d...\n", dna.sequence(), dna.location());
        String editedContent = switch (editAction) {
            case KNOCK_OUT -> "---"; // Simulate deletion
            case KNOCK_IN -> newSequence; // Simulate insertion
        };
        System.out.printf("Cas9 completed edit. New sequence: %s\n", editedContent);
        return new EditedDnaSequence(dna.location(), dna.sequence(), editedContent, editAction);
    }
}