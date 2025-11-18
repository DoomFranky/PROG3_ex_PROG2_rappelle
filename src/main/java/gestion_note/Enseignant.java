package gestion_note;

import java.time.LocalDate;

public class Enseignant extends Person{
    private final Spécialité spécialité;

    public Enseignant(String id, String name, String prenom, LocalDate dateDeNaissance, String telephone, Spécialité spécialité) {
        super(id, name, prenom, dateDeNaissance, telephone);
        this.spécialité = spécialité;
    }

    public Spécialité getSpécialié() {
        return spécialité;
    }
}


