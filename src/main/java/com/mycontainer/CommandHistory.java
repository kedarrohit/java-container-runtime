package com.mycontainer;

import java.util.*;

public class CommandHistory {
    private List<String> history;

    public CommandHistory() {
        // Load history from file
        this.history = PersistenceManager.loadHistory();
    }

    public void addCommand(String command) {
        history.add(command);
        PersistenceManager.saveHistory(history);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No history yet.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i+1) + ". " + history.get(i));
            }
        }
    }
}
