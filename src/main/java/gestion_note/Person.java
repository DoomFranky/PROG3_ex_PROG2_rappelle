package gestion_note;


import java.time.LocalDate;

public class Person {
    private final String id;
    private final String name;
    private final String prenom;
    private final LocalDate dateDeNaissance;
    private final String telephone;
    public Person(String id, String name, String prenom, LocalDate dateDeNaissance, String telephone) {
        this.id = id;
        this.name = name;
        this.prenom = prenom;
        this.dateDeNaissance = dateDeNaissance;
        this.telephone = telephone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPrenom() {
        return prenom;
    }

    public LocalDate getDateDeNaissance() {
        return dateDeNaissance;
    }

    public String getTelephone() {
        return telephone;
    }
}
