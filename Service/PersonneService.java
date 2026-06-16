package Service;

import entity.Personne;
import entity.Prof;
import entity.Etudiant;
import java.util.ArrayList;

public class PersonneService {
    private ArrayList<Prof> listeProfs = new ArrayList<>();
    private ArrayList<Etudiant> listeEtudiants = new ArrayList<>();
    private ArrayList<Personne> listePersonnes = new ArrayList<>();

    public void ajouterProf(Prof prof) {
        listeProfs.add(prof);        
        listePersonnes.add(prof);  
    }

    public void ajouterEtudiant(Etudiant etudiant) {
        listeEtudiants.add(etudiant);
        listePersonnes.add(etudiant);
    }

    public void listerProfs() {
        if (listeProfs.isEmpty()) {
            System.out.println("Aucun professeur enregistré.");
            return;
        }
        for (Prof p : listeProfs) {
            p.afficherInfo();
        }
    }

    public void listerEtudiants() {
        if (listeEtudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré.");
            return;
        }
        for (Etudiant e : listeEtudiants) {
            e.afficherInfo();
        }
    }

    public void listerToutesLesPersonnes() {
        if (listePersonnes.isEmpty()) {
            System.out.println("La liste globale est vide.");
            return;
        }
        
        System.out.println("--- LISTE DE TOUTES LES PERSONNES (POLYMORPHISME) ---");
        for (Personne p : listePersonnes) {
            p.afficherInfo(); 
        }
    }
}