package gestion_note;

import java.time.Instant;

public class ConteneurMethode {
    public double getExamGrade(Examen examen, Etudiant etudiant, Instant t){
        return etudiant
                .getExamens()
                .stream()
                .filter(e -> e.getDateExamen().equals(t) && e.equals(examen))
                .findFirst()
                .map(e -> e.getNotes().stream().filter(note -> note.getDateNote().equals(t)).findFirst().get())
                .get().getNote();
    }
    public double getCourseGrade(Cours cours, Etudiant etudiant, Instant t){
        return etudiant.getExamens().stream()
                .filter(examen -> examen.getCours().equals(cours))
                .findFirst()
                .orElse(null)
                .getNote()
                .getNote();
    }
}
