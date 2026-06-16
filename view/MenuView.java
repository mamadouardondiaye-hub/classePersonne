package view;

import entity.Prof;
import entity.Etudiant;
import Service.PersonneService;
import utils.Saisie;

public class MenuView {
    private PersonneService service = new PersonneService();

    public void démarrerMenu() {
        int choix = 0;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ajouter un professeur");
            System.out.println("2. Ajouter un étudiant");
            System.out.println("3. Lister les professeurs");
            System.out.println("4. Lister les étudiants");
            System.out.println("5. Lister toutes les personnes");
            System.out.println("6. Quitter");
            
            choix = Saisie.lireEntier("Votre choix : ");
            System.out.println();

            switch (choix) {
                case 1:
                    formulaireAjoutProf();
                    break;
                case 2:
                    formulaireAjoutEtudiant();
                    break;
                case 3:
                    System.out.println("--- LISTE DES PROFESSEURS ---");
                    service.listerProfs();
                    break;
                case 4:
                    System.out.println("--- LISTE DES ÉTUDIANTS ---");
                    service.listerEtudiants();
                    break;
                case 5:
                    service.listerToutesLesPersonnes();
                    break;
                case 6:
                    System.out.println("Fin du programme. Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide. Veuillez recommencer.");
            }
        } while (choix != 6);
    }

    private void formulaireAjoutProf() {
        System.out.println("--- FORMULAIRE AJOUT PROFESSEUR ---");
        String nom = Saisie.lireTexte("Nom : ");
        String prenom = Saisie.lireTexte("Prénom : ");
        String email = Saisie.lireTexte("Email : ");
        String grade = Saisie.lireTexte("Grade : ");
        String specialite = Saisie.lireTexte("Spécialité : ");

        Prof nouveauProf = new Prof(nom, prenom, email, grade, specialite);
        service.ajouterProf(nouveauProf);
        System.out.println("Professeur ajouté avec succès !");
    }

    private void formulaireAjoutEtudiant() {
        System.out.println("--- FORMULAIRE AJOUT ÉTUDIANT ---");
        String nom = Saisie.lireTexte("Nom : ");
        String prenom = Saisie.lireTexte("Prénom : ");
        String email = Saisie.lireTexte("Email : ");
        String matricule = Saisie.lireTexte("Matricule : ");
        String filiere = Saisie.lireTexte("Filière : ");

        Etudiant nouvelEtudiant = new Etudiant(nom, prenom, email, matricule, filiere);
        // Envoi au service
        service.ajouterEtudiant(nouvelEtudiant);
        System.out.println("Étudiant ajouté avec succès !");
    }
}