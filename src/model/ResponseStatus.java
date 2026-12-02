package model;

/**
 * Represents the current state of a language-model response.
 */
public enum ResponseStatus {
    /**The request has not started yet. */
    WAITING("Waiting"),

    /**The request is in progress. */
    RUNNING("Running..."),

    /**The request was completed successfully. */
    SUCCESS("Success"),

    /**The request failed because of an error. */
    FAILED("Failed"),

    /**The request exceeded its allowed time limit. */
    TIMEOUT("Timed out"),

    /**The request returned an invalid response. */
    INVALID_RESPONSE("Invalid response");

    private final String label;

    /**
     * Constructs a response status
     * 
     * @param label the user-facing label for this status
     */
    ResponseStatus(String label) {
        this.label = label;
    }

    /**
     * Returns the user-facing label for this status
     * 
     * @return the status label
     */
    public String getLabel() {
        return label;
    }

    /**
     * Returns the status label with the request time included
     * 
     * @param timeMs the request time in milliseconds
     * @return the status label with the request time
     */
    public String getLabelWithTime(long timeMs) {
        return label + " - " + timeMs + " ms";
    }
}
