package gestion_note;

import java.time.Instant;

public class Note {
    private final double note;
    private final Instant dateNote;
    private final String motif;

    public Note(double note, Instant dateNote, String motif) {
        this.note = note;
        this.dateNote = dateNote;
        this.motif = motif;
    }

    public double getNote() {
        return note;
    }

    public Instant getDateNote() {
        return dateNote;
    }

    public String getMotif() {
        return motif;
    }
}
