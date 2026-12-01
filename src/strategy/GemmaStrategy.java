package strategy;

import client.OllamaClient;

/**
 * Strategy for generating responses with the Gemma Ollama model.
 */
public class GemmaStrategy extends AbstractLLMStrategy {
    private static final String DISPLAY_NAME = "Gemma";
    private static final String MODEL_ID = "gemma3:1b";

    /**
     * Creates a Gemma strategy using the shared Ollama client.
     *
     * @param client the client used to send requests
     * @throws NullPointerException if client is null
     */
    public GemmaStrategy(OllamaClient client) {
        super(client, DISPLAY_NAME, MODEL_ID);
    }

}
