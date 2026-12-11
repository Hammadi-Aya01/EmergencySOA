package client.rest;

import client.model.Urgence;
import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;

import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

//Client du service REST : envoie les requêtes HTTP (GET, POST, PUT, DELETE) et convertit le JSON en objets Java 
public class UrgenceRestClient {

    private final String baseUrl;

    // host = "localhost" ou l'adresse IP de la machine où tourne Tomcat
    public UrgenceRestClient(String host) {
        baseUrl = "http://" + host + ":8080/MyEmergencyREST/api/urgences";
    }

    private final HttpClient http = HttpClient.newHttpClient();
    private final Jsonb jsonb = JsonbBuilder.create();
    private static final Type LISTE_URGENCES = new ArrayList<Urgence>() {}.getClass().getGenericSuperclass();

    // GET /urgences ou GET /urgences?service=...
    public List<Urgence> lister(String service) throws ServiceException {
        String url = service == null ? baseUrl : baseUrl + "?service=" + URLEncoder.encode(service, StandardCharsets.UTF_8);
        String json = envoyer(HttpRequest.newBuilder(URI.create(url)).GET());
        return jsonb.fromJson(json, LISTE_URGENCES);
    }

    // POST /urgences
    public Urgence ajouter(Urgence u) throws ServiceException {
        String json = envoyer(HttpRequest.newBuilder(URI.create(baseUrl))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonb.toJson(u))));
        return jsonb.fromJson(json, Urgence.class);
    }

    // PUT /urgences/{id}
    public void modifier(int id, Urgence u) throws ServiceException {
        envoyer(HttpRequest.newBuilder(URI.create(baseUrl + "/" + id))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonb.toJson(u))));
    }

    // DELETE /urgences/{id}
    public void supprimer(int id) throws ServiceException {
        envoyer(HttpRequest.newBuilder(URI.create(baseUrl + "/" + id)).DELETE());
    }

    private String envoyer(HttpRequest.Builder requete) throws ServiceException {
        HttpResponse<String> reponse;
        try {
            reponse = http.send(requete.header("Accept", "application/json").build(),
                    HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new ServiceException("Service REST injoignable (" + baseUrl + "). Tomcat est-il démarré ?");
        }
        int code = reponse.statusCode();
        if (code >= 200 && code < 300) {
            return reponse.body();
        }
        String message = reponse.body();
        try {
            Map<?, ?> erreur = jsonb.fromJson(reponse.body(), Map.class);
            message = String.valueOf(erreur.get("erreur"));
        } catch (Exception ignored) {
        }
        throw new ServiceException("Erreur HTTP " + code + " : " + message);
    }
}
