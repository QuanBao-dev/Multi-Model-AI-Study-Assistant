package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The Model in MVC: holds the model names, the current question and each
 * model's answer. Knows nothing about Swing or strategies, only model names.
 */
public class QuerySession {
    private List<String> modelNames = new ArrayList<>();
    private String question = "";
    private final Map<String, LLMResponse> responses = new LinkedHashMap<>();
    private final List<ModelObserver> observers = new ArrayList<>();

    /**
     * Registers an observer with this Model
     * 
     * @param observer the observer to register
     */
    public void addObserver(ModelObserver observer) {
        observers.add(observer);
    }

    /**
     * Returns the names of the language models used by the application
     * 
     * @return an unmodifiable list of model names
     */
    public List<String> getModelNames() {
        return Collections.unmodifiableList(modelNames);
    }

    /** 
     * Sets the language models that will participate in future queries. 
     * Each model recieves an initial "Waiting" response. Observers are notified after the model list and responses are updated.
     * 
     * @param modelNames the list of model names
     */
    public void setModelNames(List<String> modelNames) {
        this.modelNames = new ArrayList<>(modelNames);
        responses.clear();
        for (String name : this.modelNames) {
            responses.put(name, LLMResponse.waiting(name));
        }
        notifyObservers();
    }

    /**
     * Begins a new query.
     * The current question is stored and every model is assigned a "Running" response. Observers are then notified.
     * 
     * @param question the question submitted by the user
     */
    public void beginQuery(String question) {
        this.question = question;
        responses.clear();
        for (String name : modelNames) {
            responses.put(name, LLMResponse.running(name));
        }
        notifyObservers();
    }

    /**
     *  Stores the response for a language model and notifies all observers.
     * 
     * @param modelName the name of the language model
     * @param response the response from the language model
     */
    public void updateResponse(String modelName, LLMResponse response) {
        responses.put(modelName, response);
        notifyObservers();
    }

    /**
     * Returns the current response for a language model.
     * If no response has been stored a "Waiting" response is returned.
     * 
     * @param modelName the name of the language model
     * @return the model's current response, or a "Waiting" response if none has been stored
     */
    public LLMResponse getResponse(String modelName) {
        LLMResponse response = responses.get(modelName);
        return response != null ? response : LLMResponse.waiting(modelName);
    }

    /**
     * Returns the current responses in the order of the model names.
     * 
     * @return a list of the current responses for each model
     */
    public List<LLMResponse> getResponses() {
        List<LLMResponse> list = new ArrayList<>();
        for (String name : modelNames) {
            list.add(getResponse(name));
        }
        return list;
    }

    /**
     * Returns the current user question
     * 
     * @return the current question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Notifies all registered observers that the model has changed.
     */
    private void notifyObservers() {
        for (ModelObserver observer : observers) {
            observer.modelChanged();
        }
    }
}
