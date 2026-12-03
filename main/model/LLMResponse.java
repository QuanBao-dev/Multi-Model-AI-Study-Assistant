package model;

/**
 * Represents the result of a model's answer. Immutable: make a new one instead of changing it.
 * Stores the model name, response status, response text, elapsed request time, and any error message.
 */
public final class LLMResponse {
    private final String modelName;
    private final ResponseStatus status;
    private final String text;
    private final long responseTimeMs;
    private final String errorMessage;

    /**
     * Constructs an LLM response.
     * 
     * @param modelName the name of the language model
     * @param status the status of the request
     * @param text the response text or error text
     * @param responseTimeMs the time taken by the request in milliseconds
     * @param errorMessage the error message, or null if no error  
     */
    private LLMResponse(String modelName, ResponseStatus status, String text,
                        long responseTimeMs, String errorMessage) {
        this.modelName = modelName;
        this.status = status;
        this.text = text;
        this.responseTimeMs = responseTimeMs;
        this.errorMessage = errorMessage;
    }

    /**
     * Creates a response with a waiting status.
     * 
     * @param modelName the name of the language model
     * @return a waiting response
     */ 
    public static LLMResponse waiting(String modelName) {
        return new LLMResponse(modelName, ResponseStatus.WAITING, "", 0, null);
    }

    /**
     * Creates a response with a running status.
     * 
     * @param modelName the name of the language model
     * @return a running response
     */
    public static LLMResponse running(String modelName) {
        return new LLMResponse(modelName, ResponseStatus.RUNNING, "", 0, null);
    }

    /**
     * Creates a successful response
     * 
     * @param modelName the name of the language model
     * @param text the generated response text
     * @param timeMs the request time in milliseconds
     * @return a successful response
     */
    public static LLMResponse success(String modelName, String text, long timeMs) {
        return new LLMResponse(modelName, ResponseStatus.SUCCESS, text, timeMs, null);
    }

    /**
     * Creates a failed response
     * 
     * @param modelName the name of the language model
     * @param error the error message
     * @param timeMs the request time in milliseconds
     * @return a failed response
     */
    public static LLMResponse failure(String modelName, String error, long timeMs) {
        return new LLMResponse(modelName, ResponseStatus.FAILED, error, timeMs, error);
    }

    /**
     * Creates a response for a request that exceeded the timeout limit
     * @param modelName the name of the language model
     * @param error the error message
     * @param timeMs the request time in milliseconds
     * @return a timeout response
     */
    public static LLMResponse timeout(String modelName, String error, long timeMs) {
        return new LLMResponse(modelName, ResponseStatus.TIMEOUT, error, timeMs, error);
    }

    /**
     * Creates a response for an empty or invalid model response
     * 
     * @param modelName the name of the language model
     * @param reason the reason for the invalid response
     * @param timeMs the request time in milliseconds
     * @return an invalid response
     */
    public static LLMResponse invalid(String modelName, String reason, long timeMs) {
        return new LLMResponse(modelName, ResponseStatus.INVALID_RESPONSE, reason, timeMs, reason);
    }

    /**
     * Returns the name of the language model
     * 
     * @return the model name
     */
    public String getModelName() {
        return modelName;
    }

    /**
     * Returns the reponse status
     * 
     * @return the response status
     */
    public ResponseStatus getStatus() {
        return status;
    }

   /**
    * Returns the status text displayed by the View
    * 
    * @return a formatted status string 
    */
    public String getStatusString() {
        if (status == ResponseStatus.SUCCESS) {
            return status.getLabelWithTime(responseTimeMs);
        } else {
            return status.getLabel();
        }
    }

    /**
     * Returns the generated response text
     * 
     * @return the response text
     */
    public String getText() {
        return text;
    }

    /**
     * Returns the amount of time taken by the request in milliseconds
     * 
     * @return the response time in milliseconds
     */
    public long getResponseTimeMs() {
        return responseTimeMs;
    }

    /**
     * Returns the error message for failed requests
     * 
     * @return the error message or null if no error
     */
    public String getErrorMessage() {
        return errorMessage;
    }
}
