package gestion_note;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

public class Examen {
    private final String id;
    private final Cours cours;
    private final Instant dateExamen;
    private final List<Note> notes;
    private final int coefficient;
    public Examen(List<Note> notes, Cours cours,Instant dateExamen, String id,int coefficient) {
        this.notes = notes;
        this.cours = cours;
        this.id = id;
        this.dateExamen = dateExamen;
        this.coefficient = coefficient;
    }

    public String getId() {
        return id;
    }

    public Cours getCours() {
        return cours;
    }

    public Instant getDateExamen() {
        return dateExamen;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public int getCoefficient() {
        return coefficient;
    }
    
    public Note getNote() {
        return notes.stream().max(Comparator.comparing(Note::getDateNote)).orElse(null);
    }

    @Override
    public String toString() {
        return "Examen{" + "id=" + id + ", cours=" + cours + '}';
    }
}
