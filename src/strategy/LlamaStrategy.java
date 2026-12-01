package strategy;

import client.OllamaClient;

/**
 * Strategy for generating responses with the Llama Ollama model.
 */
public class LlamaStrategy extends AbstractLLMStrategy {
    private static final String DISPLAY_NAME = "Llama";
    private static final String MODEL_ID = "llama3.2:1b";

    /**
     * Creates a Llama strategy using the shared Ollama client.
     *
     * @param client the client used to send requests
     * @throws NullPointerException if client is null
     */
    public LlamaStrategy(OllamaClient client) {
        super(client, DISPLAY_NAME, MODEL_ID);
    }

}
