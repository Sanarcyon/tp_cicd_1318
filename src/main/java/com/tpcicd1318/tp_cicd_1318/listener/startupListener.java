package com.tpcicd1318.tp_cicd_1318.listener;


import com.tpcicd1318.tp_cicd_1318.model.Etudiant;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.util.ArrayList;
import java.util.List;

@WebListener
public class startupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Création de la structure de données
        List<Etudiant> registreEtudiants = new ArrayList<>();

        // Création et ajout des 5 enregistrement
        registreEtudiants.add(new Etudiant("Bussière", "Jason", "Analyste-Programmeur"));
        registreEtudiants.add(new Etudiant("Tremblay", "Marc", "Administration de réseaux"));
        registreEtudiants.add(new Etudiant("Gagnon", "Julie", "Développement Front-End"));
        registreEtudiants.add(new Etudiant("Roy", "Martin", "Sécurité informatique"));
        registreEtudiants.add(new Etudiant("Lavoie", "Sophie", "Assurance Qualité (QA)"));

        //Affichage dans la console
        System.out.println("\n==========================================================================================");
        System.out.println("DÉMARRAGE DE L'APPLICATION: Liste des étudiants");
        System.out.println("==========================================================================================");

        for (Etudiant etudiant : registreEtudiants) {
            System.out.println(etudiant.toString());
        }
        System.out.println("==========================================================================================");
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Arrêt de l'application");
    }
}
