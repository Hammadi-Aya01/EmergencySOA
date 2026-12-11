package metier;

import model.EmergencyResponse;

import java.util.LinkedHashMap;
import java.util.Map;

// Couche métier du Gateway (ne dépend pas de SOAP) :
// 1. vérifie l'urgence  2. la classe par mots-clés  3. prépare la réponse du service choisi
public class GatewayMetier {

    // Map : service -> ses mots-clés (anglais et français)
    private static final Map<String, String[]> MOTS_CLES = new LinkedHashMap<>();

    static {
        MOTS_CLES.put("AMBULANCE", new String[]{
                "blood", "bleeding", "wound", "injury", "accident", "unconscious", "hurt", "pain",
                "medical", "doctor", "heart", "breathing", "sick", "collapsed", "broken",
                "sang", "saigne", "blessé", "blesse", "blessure", "inconscient", "douleur", "malade",
                "médecin", "medecin", "coeur", "respire", "évanoui", "evanoui", "cassé", "casse"});
        MOTS_CLES.put("FIRE", new String[]{
                "fire", "smoke", "burning", "explosion", "heat", "gas leak", "flame", "blaze",
                "combustion", "ash",
                "feu", "incendie", "fumée", "fumee", "brûle", "brule", "fuite de gaz", "flamme"});
        MOTS_CLES.put("POLICE", new String[]{
                "aggression", "crime", "violence", "fight", "hitting", "theft", "knife", "robbery",
                "attack", "weapon", "burglar", "stolen", "assault", "threat", "danger",
                "agression", "bagarre", "vol ", "volé", "vole", "couteau", "arme", "attaque",
                "menace", "cambriol"});
    }

    // Nombre d'urgences reçues
    private int totalRequests = 0;

    // Opération submitEmergency
    public EmergencyResponse submitEmergency(String description, String location, int priority)
            throws UrgenceInvalideException {
        // 1. Vérification : une donnée invalide devient une SOAP Fault
        if (description == null || description.isBlank()) {
            throw new UrgenceInvalideException("La description de l'urgence est obligatoire.");
        }
        if (location == null || location.isBlank()) {
            throw new UrgenceInvalideException("La localisation est obligatoire.");
        }
        if (priority < 1 || priority > 10) {
            throw new UrgenceInvalideException("La priorité doit être entre 1 (la plus urgente) et 10.");
        }
        incrementer();
        String id = "EMG-" + System.currentTimeMillis();
        String lieu = location.trim();
        System.out.println("[GATEWAY] Urgence reçue " + id + " : " + description.trim() + " à " + lieu
                + " (priorité " + priority + ")");

        // 2. Classification par mots-clés
        String service = classer(description);
        System.out.println("[GATEWAY] Classée : " + service);

        // 3. Traitement simulé : plus la priorité est petite (urgente), plus la réponse est rapide
        try {
            Thread.sleep(priority * 500L);
        } catch (InterruptedException e) {
            return new EmergencyResponse(id, service, "ERROR", "Service interrupted");
        }
        return new EmergencyResponse(id, service, "DISPATCHED", message(service, lieu, priority));
    }

    // Opération getServiceStatus
    public String getServiceStatus(String serviceType) throws UrgenceInvalideException {
        if (serviceType == null || !MOTS_CLES.containsKey(serviceType.trim().toUpperCase())) {
            throw new UrgenceInvalideException("Service inconnu : '" + serviceType
                    + "'. Valeurs possibles : AMBULANCE, FIRE, POLICE.");
        }
        return "ONLINE";
    }

    // Opération getTotalRequestsHandled
    public synchronized int getTotalRequestsHandled() {
        return totalRequests;
    }

    // Chaque mot-clé trouvé donne 2 points au service ; le meilleur score gagne (POLICE par défaut)
    private String classer(String description) {
        String texte = description.toLowerCase();
        String meilleur = "POLICE";
        int meilleurScore = 0;
        for (Map.Entry<String, String[]> e : MOTS_CLES.entrySet()) {
            int score = 0;
            for (String mot : e.getValue()) {
                if (texte.contains(mot)) {
                    score += 2;
                }
            }
            if (score > meilleurScore) {
                meilleurScore = score;
                meilleur = e.getKey();
            }
        }
        return meilleur;
    }

    // Message du service d'intervention choisi
    private String message(String service, String lieu, int priority) {
        switch (service) {
            case "AMBULANCE":
                return "Ambulance dispatched to " + lieu + ". ETA: " + (priority <= 5 ? 5 : 10)
                        + " minutes. Medical team en route.";
            case "FIRE":
                return "Fire brigade dispatched to " + lieu + ". " + (priority <= 3 ? 3 : 2)
                        + " fire trucks en route. Evacuate the area!";
            default:
                return "Police units dispatched to " + lieu + ". " + (priority <= 4 ? 3 : 2)
                        + " patrol cars en route. Secure the area!";
        }
    }

    // synchronized : plusieurs clients peuvent envoyer une urgence en même temps
    private synchronized void incrementer() {
        totalRequests++;
    }
}
