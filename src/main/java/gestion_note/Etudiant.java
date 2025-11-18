package gestion_note;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.Instant;

public class Etudiant extends Person{
    private final String groupe;
    private final Tuteur tuteur;
    private final List<Examen> Examens;

    public Etudiant(String id, String name, String prenom, LocalDate dateDeNaissance, String telephone, String groupe, Tuteur tuteur) {
        super(id, name, prenom, dateDeNaissance, telephone);
        this.groupe = groupe;
        this.tuteur = tuteur;
        this.Examens = new ArrayList<>();
    }

    public String getGroupe() {
        return groupe;
    }

    public Tuteur getTuteur() {
        return tuteur;
    }

    public List<Examen> getExamens() {
        return Examens;
    }

    public Examen getExamen(Instant DateExamen,Cours coursExamen){
        return Examens.stream()
                .filter(e -> e.getDateExamen().equals(DateExamen) && e.getCours().equals(coursExamen))
                .findFirst()
                .orElse(null);
    }
}
