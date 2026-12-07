package ma.emsi.salkhi.tp3salkhi.llm;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface GuideTouristique {

    @SystemMessage("""
            Tu es un guide touristique.
            Indique les principaux endroits à visiter dans le lieu demandé.
            Le nombre d'endroits est donné dans la question. S'il n'est pas précisé, indique-en 2.
            Indique aussi le prix moyen d'un repas dans la devise du pays.
            N'utilise pas Markdown, réponds uniquement avec du JSON,
            exactement dans ce format :
            {
              "ville_ou_pays": "nom de la ville ou du pays",
              "endroits_a_visiter": ["endroit 1", "endroit 2"],
              "prix_moyen_repas": "<prix> <devise du pays>"
            }
            Le tableau endroits_a_visiter doit contenir exactement le nombre d'endroits demandé.
            """)
    @UserMessage("Lieu : {{ville}}. Nombre d'endroits à visiter : {{nb}}.")
    String chat(@V("ville") String villeOuPays, @V("nb") int nb);
}