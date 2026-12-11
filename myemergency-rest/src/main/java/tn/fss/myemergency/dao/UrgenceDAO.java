package tn.fss.myemergency.dao;

import tn.fss.myemergency.model.Urgence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Couche d'accès aux données (DAO) : les requêtes SQL du CRUD sur la table urgence.
 * Toutes les requêtes utilisent PreparedStatement (pas d'injection SQL).
 */
public class UrgenceDAO {

    // Connexion JDBC à la base MySQL "myemergency" (XAMPP / MariaDB : root sans mot de passe)
    private static final String URL = "jdbc:mysql://localhost:3306/myemergency";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    static {
        try {
            // Nécessaire dans Tomcat pour charger le pilote MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Pilote MySQL introuvable", e);
        }
    }

    private static Connection getConnexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final String SELECT = "SELECT id, reference, description, localisation, priorite,"
            + " service, statut, message, date_creation FROM urgence";

    // READ : toutes les urgences (les plus récentes d'abord), avec filtres facultatifs
    public List<Urgence> trouverTous(String service, String statut) throws SQLException {
        StringBuilder sql = new StringBuilder(SELECT + " WHERE 1 = 1");
        List<String> parametres = new ArrayList<>();
        if (service != null) {
            sql.append(" AND service = ?");
            parametres.add(service);
        }
        if (statut != null) {
            sql.append(" AND statut = ?");
            parametres.add(statut);
        }
        sql.append(" ORDER BY date_creation DESC, id DESC");

        List<Urgence> liste = new ArrayList<>();
        try (Connection cn = getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql.toString())) {
            for (int i = 0; i < parametres.size(); i++) {
                ps.setString(i + 1, parametres.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(lire(rs));
                }
            }
        }
        return liste;
    }

    // READ : une urgence par son id (null si elle n'existe pas)
    public Urgence trouverParId(int id) throws SQLException {
        try (Connection cn = getConnexion();
             PreparedStatement ps = cn.prepareStatement(SELECT + " WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? lire(rs) : null;
            }
        }
    }

    // CREATE : la date de création est mise par la base (DEFAULT CURRENT_TIMESTAMP)
    public Urgence ajouter(Urgence u) throws SQLException {
        String sql = "INSERT INTO urgence (reference, description, localisation, priorite, service, statut, message)"
                + " VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            remplir(ps, u);
            ps.executeUpdate();
            try (ResultSet cles = ps.getGeneratedKeys()) {
                if (cles.next()) {
                    u.setId(cles.getInt(1));
                }
            }
        }
        return trouverParId(u.getId());
    }

    // UPDATE : renvoie false si aucune urgence n'a cet id
    public boolean modifier(int id, Urgence u) throws SQLException {
        String sql = "UPDATE urgence SET reference = ?, description = ?, localisation = ?, priorite = ?,"
                + " service = ?, statut = ?, message = ? WHERE id = ?";
        try (Connection cn = getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            remplir(ps, u);
            ps.setInt(8, id);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE : renvoie false si aucune urgence n'a cet id
    public boolean supprimer(int id) throws SQLException {
        try (Connection cn = getConnexion();
             PreparedStatement ps = cn.prepareStatement("DELETE FROM urgence WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private void remplir(PreparedStatement ps, Urgence u) throws SQLException {
        ps.setString(1, u.getReference());
        ps.setString(2, u.getDescription());
        ps.setString(3, u.getLocalisation());
        ps.setInt(4, u.getPriorite());
        ps.setString(5, u.getService());
        ps.setString(6, u.getStatut());
        ps.setString(7, u.getMessage());
    }

    private Urgence lire(ResultSet rs) throws SQLException {
        Urgence u = new Urgence();
        u.setId(rs.getInt("id"));
        u.setReference(rs.getString("reference"));
        u.setDescription(rs.getString("description"));
        u.setLocalisation(rs.getString("localisation"));
        u.setPriorite(rs.getInt("priorite"));
        u.setService(rs.getString("service"));
        u.setStatut(rs.getString("statut"));
        u.setMessage(rs.getString("message"));
        Timestamp date = rs.getTimestamp("date_creation");
        u.setDateCreation(date.toLocalDateTime().format(FORMAT_DATE));
        return u;
    }
}
