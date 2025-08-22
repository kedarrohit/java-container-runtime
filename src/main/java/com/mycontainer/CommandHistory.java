package com.mycontainer;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CommandHistory {
    private List<String> history = new ArrayList<>();
    private final String historyFile = "history.txt";
public int size() {
    return history.size();
}
    public CommandHistory() {
        loadHistory();
    }

    public void addCommand(String command) {
        history.add(command);
        saveCommand(command);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("(no commands in history)");
            return;
        }
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ": " + history.get(i));
        }
    }

    public void showLast(int n) {
        if (history.isEmpty()) {
            System.out.println("(no commands in history)");
            return;
        }
        int start = Math.max(0, history.size() - n);
        for (int i = start; i < history.size(); i++) {
            System.out.println((i + 1) + ": " + history.get(i));
        }
    }

    public void search(String keyword) {
        boolean found = false;
        for (int i = 0; i < history.size(); i++) {
            String cmd = history.get(i);
            if (cmd.contains(keyword)) {
                System.out.println((i + 1) + ": " + cmd);
                found = true;
            }
        }
        if (!found) {
            System.out.println("⚠️ No history entry found with keyword: " + keyword);
        }
    }

    // 🔹 Get command by index (1-based)
    public String getCommand(int index) {
        if (index < 1 || index > history.size()) {
            return null;
        }
        return history.get(index - 1);
    }

    private void saveCommand(String command) {
        try (FileWriter fw = new FileWriter(historyFile, true)) {
            fw.write(command + "\n");
        } catch (IOException e) {
            System.out.println("❌ Failed to write history: " + e.getMessage());
        }
    }

    private void loadHistory() {
        File file = new File(historyFile);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                history.add(line);
            }
        } catch (IOException e) {
            System.out.println("❌ Failed to load history: " + e.getMessage());
        }
    }
}