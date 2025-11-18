package gestion_note;

public class Cours {
    private final String id;
    private final Label label;
    private final int crédit;
    private final Enseignant enseignant;

    public Cours(Enseignant enseignant, int crédit, Label label, String id) {
        this.enseignant = enseignant;
        this.crédit = crédit;
        this.label = label;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Label getLabel() {
        return label;
    }

    public int getCrédit() {
        return crédit;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }
}
