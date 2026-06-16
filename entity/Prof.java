package entity;

public class Prof extends Personne {
    private String grade;
    private String specialite;

    public Prof(String nom, String prenom, String email, String grade, String specialite) {
        super(nom, prenom, email);
        this.grade = grade;
        this.specialite = specialite;
    }

    @Override
    public void afficherInfo() {
        super.afficherInfo();
        System.out.println(" | Grade : " + grade + " | Spécialité : " + specialite);
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }
}
