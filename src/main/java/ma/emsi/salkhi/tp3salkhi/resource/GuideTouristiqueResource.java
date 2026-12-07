package ma.emsi.salkhi.tp3salkhi.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import ma.emsi.salkhi.tp3salkhi.llm.LlmClient;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    /**
     * Retourne un document JSON décrivant les endroits à visiter
     * et le prix moyen d'un repas pour la ville ou le pays reçu dans l'URL.
     *
     * @param villeOuPays nom de la ville ou du pays
     * @return la réponse JSON du guide touristique
     */
    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces("application/json")
    public String endroitsDeVisite(@PathParam("ville_ou_pays") String villeOuPays) {
        return llmClient.envoyer(villeOuPays);
    }
}