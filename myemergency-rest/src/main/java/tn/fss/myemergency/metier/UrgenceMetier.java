package tn.fss.myemergency.metier;

import tn.fss.myemergency.dao.UrgenceDAO;
import tn.fss.myemergency.model.Urgence;

import java.sql.SQLException;
import java.util.List;

/**
 * Couche métier : vérifie les données (mêmes règles que le schéma XSD)
 * avant d'appeler le DAO. Une donnée invalide lève IllegalArgumentException.
 */
public class UrgenceMetier {

    public static final List<String> SERVICES = List.of("AMBULANCE", "FIRE", "POLICE");
    public static final List<String> STATUTS = List.of("DISPATCHED", "TERMINEE");

    private final UrgenceDAO dao = new UrgenceDAO();

    public List<Urgence> lister(String service, String statut) throws SQLException {
        if (service != null && !SERVICES.contains(service)) {
            throw new IllegalArgumentException("Service inconnu : " + service + ". Valeurs possibles : " + SERVICES);
        }
        if (statut != null && !STATUTS.contains(statut)) {
            throw new IllegalArgumentException("Statut inconnu : " + statut + ". Valeurs possibles : " + STATUTS);
        }
        return dao.trouverTous(service, statut);
    }

    public Urgence trouver(int id) throws SQLException {
        return dao.trouverParId(id);
    }

    public Urgence ajouter(Urgence u) throws SQLException {
        valider(u);
        return dao.ajouter(u);
    }

    public boolean modifier(int id, Urgence u) throws SQLException {
        valider(u);
        return dao.modifier(id, u);
    }

    public boolean supprimer(int id) throws SQLException {
        return dao.supprimer(id);
    }

    // Validation des entrées
    private void valider(Urgence u) {
        if (u == null) {
            throw new IllegalArgumentException("Le corps de la requête (JSON de l'urgence) est obligatoire.");
        }
        if (estVide(u.getReference()) || estVide(u.getDescription()) || estVide(u.getLocalisation())) {
            throw new IllegalArgumentException("La référence, la description et la localisation sont obligatoires.");
        }
        if (u.getPriorite() < 1 || u.getPriorite() > 10) {
            throw new IllegalArgumentException("La priorité doit être entre 1 et 10.");
        }
        if (!SERVICES.contains(u.getService())) {
            throw new IllegalArgumentException("Service invalide. Valeurs possibles : " + SERVICES);
        }
        if (estVide(u.getStatut())) {
            u.setStatut("DISPATCHED");
        }
        if (!STATUTS.contains(u.getStatut())) {
            throw new IllegalArgumentException("Statut invalide. Valeurs possibles : " + STATUTS);
        }
    }

    private boolean estVide(String s) {
        return s == null || s.isBlank();
    }
}
