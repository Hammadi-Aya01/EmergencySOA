package tn.fss.myemergency.rest;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.core.Context;
import tn.fss.myemergency.metier.UrgenceMetier;
import tn.fss.myemergency.model.Urgence;
import tn.fss.myemergency.model.Message;
import java.net.URI;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
@Path("/urgences")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UrgenceResource {

    private final UrgenceMetier metier = new UrgenceMetier();

    @GET
    public Response lister(@QueryParam("service") String service, @QueryParam("statut") String statut) {
        try {
            return Response.ok(metier.lister(service, statut)).build();              
        } catch (IllegalArgumentException e) {
            return erreur(Response.Status.BAD_REQUEST, e.getMessage());               
        } catch (SQLException e) {
            return erreurBD(e);
        }
    }

    @GET
    @Path("/{id}")
    public Response trouver(@PathParam("id") int id) {
        try {
            Urgence u = metier.trouver(id);
            if (u == null) {
                return erreur(Response.Status.NOT_FOUND, "Aucune urgence avec l'id " + id);  
            }
            return Response.ok(u).build();                                            
        } catch (SQLException e) {
            return erreurBD(e);
        }
    }

    @POST
    public Response ajouter(Urgence u, @Context UriInfo uriInfo) {
        try {
            Urgence cree = metier.ajouter(u);
            URI uri = uriInfo.getAbsolutePathBuilder().path(String.valueOf(cree.getId())).build();
            return Response.created(uri).entity(cree).build();                        
        } catch (IllegalArgumentException e) {
            return erreur(Response.Status.BAD_REQUEST, e.getMessage());               
        } catch (SQLException e) {
            return erreurBD(e);
        }
    }

    @PUT
    @Path("/{id}")
    public Response modifier(@PathParam("id") int id, Urgence u) {
        try {
            if (!metier.modifier(id, u)) {
                return erreur(Response.Status.NOT_FOUND, "Aucune urgence avec l'id " + id);   
            }
            return Response.ok(metier.trouver(id)).build();                          
        } catch (IllegalArgumentException e) {
            return erreur(Response.Status.BAD_REQUEST, e.getMessage());             
        } catch (SQLException e) {
            return erreurBD(e);
        }
    }

    @DELETE
    @Path("/{id}")
    public Response supprimer(@PathParam("id") int id) {
        try {
            if (!metier.supprimer(id)) {
                return erreur(Response.Status.NOT_FOUND, "Aucune urgence avec l'id " + id);   // 404
            }
            return Response.noContent().build();                                      // 204
        } catch (SQLException e) {
            return erreurBD(e);
        }
    }

    // Contrainte de la base violée (ex. référence déjà enregistrée) -> 409, autre problème -> 500
    private Response erreurBD(SQLException e) {
        if (e instanceof SQLIntegrityConstraintViolationException) {
            return erreur(Response.Status.CONFLICT, "Contrainte de la base non respectée (référence déjà enregistrée ?)");
        }
        return erreur(Response.Status.INTERNAL_SERVER_ERROR, "Erreur base de données : " + e.getMessage());
    }

    private Response erreur(Response.Status statut, String texte) {
        return Response.status(statut).entity(new Message(texte)).build();
    }
}
