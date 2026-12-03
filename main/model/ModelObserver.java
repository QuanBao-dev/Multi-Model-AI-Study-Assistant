package model;

/**
 * Defines an observer that is notified when the model changes.
 * Views implement this interface so they can refresh themselves after the model updates its state.
 */
public interface ModelObserver {
    /**
     * Called when the observed model changes
     */
    void modelChanged();
}
