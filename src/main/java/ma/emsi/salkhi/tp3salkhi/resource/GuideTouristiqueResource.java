package ma.emsi.salkhi.tp3salkhi.resource;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;

@Path("/guide")
public class GuideTouristiqueResource {

    /**
     * Retourne un tableau JSON contenant le nom de la ville ou du pays reçu dans l'URL.
     *
     * @param villeOuPays nom de la ville ou du pays
     * @return un tableau dont le seul élément est ce nom
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String[] endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
        return new String[]{villeOuPays};
    }
}