package com.example.javavisualizer.model;

import java.time.LocalDateTime;

public class ExecutionStep {
    private int stepNumber;
    private String description;
    private String codeLine;
    private String variableState;
    private LocalDateTime timestamp;
    private String stackTrace;

    public ExecutionStep() {}

    public ExecutionStep(int stepNumber, String description, String codeLine, String variableState) {
        this.stepNumber = stepNumber;
        this.description = description;
        this.codeLine = codeLine;
        this.variableState = variableState;
        this.timestamp = LocalDateTime.now();
    }

    // Getters and setters
    public int getStepNumber() { return stepNumber; }
    public void setStepNumber(int stepNumber) { this.stepNumber = stepNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCodeLine() { return codeLine; }
    public void setCodeLine(String codeLine) { this.codeLine = codeLine; }

    public String getVariableState() { return variableState; }
    public void setVariableState(String variableState) { this.variableState = variableState; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public String getStackTrace() { return stackTrace; }
    public void setStackTrace(String stackTrace) { this.stackTrace = stackTrace; }
}
