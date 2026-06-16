package entity;

public class Etudiant extends Personne {
    private String matricule;
    private String filiere;

    public Etudiant(String nom, String prenom, String email, String matricule, String filiere) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.filiere = filiere;
    }

    // Redéfinition de la méthode d'affichage en utiisant le polymorphisme
    @Override
    public void afficherInfo() {
        super.afficherInfo(); // Affiche d'abord les informations de base (nom, prénom, email)
        // Ajoute les détails spécifiques de l'Étudiant
        System.out.println(" | Matricule : " + matricule + " | Filière : " + filiere);
    }

    // Getters et Setters spécifiques
    public String getMatricule() { return matricule; }
    public void setMatricule(String matricule) { this.matricule = matricule; }

    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
}