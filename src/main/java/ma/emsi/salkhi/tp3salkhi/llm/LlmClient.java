package ma.emsi.salkhi.tp3salkhi.llm;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.request.ResponseFormat;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.service.AiServices;
import jakarta.enterprise.context.Dependent;

import java.io.Serializable;

@Dependent
public class LlmClient implements Serializable {

    private final GuideTouristique guide;

    public LlmClient() {
        String cle = System.getenv("GEMINI_KEY");
        ChatModel model = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .responseFormat(ResponseFormat.JSON)
                .build();
        this.guide = AiServices.builder(GuideTouristique.class)
                .chatModel(model)
                .build();
    }

    public String envoyer(String villeOuPays, int nb) {
        return this.guide.chat(villeOuPays, nb);
    }
}