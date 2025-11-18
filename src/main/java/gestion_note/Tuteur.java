package gestion_note;

import java.time.LocalDate;

public class Tuteur extends Person{
    private final String lienEtudiant;

    public Tuteur(String id, String name, String prenom, LocalDate dateDeNaissance, String telephone, String lienEtudiant) {
        super(id, name, prenom, dateDeNaissance, telephone);
        this.lienEtudiant = lienEtudiant;
    }

    public String getLienEtudiant() {
        return lienEtudiant;
    }
}
