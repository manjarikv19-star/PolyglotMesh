
package com.project.polyglotmesh.engine;

public class ExecutionResult {

    private String language;
    private String status;
    private String output;
    private String error;
    private long executionTimeMs;

    // Default constructor
    public ExecutionResult() {
    }

    // Parameterized constructor
    public ExecutionResult(
            String language,
            String status,
            String output,
            String error,
            long executionTimeMs) {

        this.language = language;
        this.status = status;
        this.output = output;
        this.error = error;
        this.executionTimeMs = executionTimeMs;
    }

    // Getters and Setters

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getOutput() {
        return output;
    }

    public void setOutput(String output) {
        this.output = output;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public long getExecutionTimeMs() {
        return executionTimeMs;
    }

    public void setExecutionTimeMs(long executionTimeMs) {
        this.executionTimeMs = executionTimeMs;
    }
}
