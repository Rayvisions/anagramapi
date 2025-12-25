package com.example.anagramapi.model;

import java.time.LocalDateTime;
import java.util.List;

public class SubmissionRecord {

    private LocalDateTime timeSubmission;
    private List<String> input;
    private long timeElapsed;
    private List<List<String>> result;

    public SubmissionRecord(LocalDateTime timeSubmission,
                            List<String> input,
                            long timeElapsed,
                            List<List<String>> result) {
        this.timeSubmission = timeSubmission;
        this.input = input;
        this.timeElapsed = timeElapsed;
        this.result = result;
    }

    public LocalDateTime getTimeSubmission() { return timeSubmission; }
    public List<String> getInput() { return input; }
    public long getTimeElapsed() { return timeElapsed; }
    public List<List<String>> getResult() { return result; }
}
