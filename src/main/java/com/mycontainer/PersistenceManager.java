package com.mycontainer;

import java.io.*;
import java.util.*;

public class PersistenceManager {
    private static final String CONTAINER_FILE = "containers.json";
    private static final String HISTORY_FILE = "history.json";

    // Save containers to JSON
    public static void saveContainers(List<Container> containers) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CONTAINER_FILE))) {
            writer.println("[");
            for (int i = 0; i < containers.size(); i++) {
                Container c = containers.get(i);
                writer.println("  {");
                writer.println("    \"name\": \"" + c.getName() + "\",");
                writer.println("    \"status\": \"" + c.getStatus() + "\",");
                writer.println("    \"createdTime\": \"" + c.getCreatedTime() + "\"");
                writer.print("  }");
                if (i < containers.size() - 1) writer.println(",");
                else writer.println();
            }
            writer.println("]");
        } catch (IOException e) {
            System.out.println("⚠️ Error saving containers: " + e.getMessage());
        }
    }

    // Load containers from JSON
    public static List<Container> loadContainers() {
        List<Container> containers = new ArrayList<>();
        File file = new File(CONTAINER_FILE);
        if (!file.exists()) return containers;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            String name = null, status = null, createdTime = null;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("\"name\"")) {
                    name = line.split(":")[1].replace("\"", "").replace(",", "").trim();
                } else if (line.startsWith("\"status\"")) {
                    status = line.split(":")[1].replace("\"", "").replace(",", "").trim();
                } else if (line.startsWith("\"createdTime\"")) {
                    createdTime = line.split(":")[1].replace("\"", "").replace(",", "").trim();
                } else if (line.startsWith("}")) {
                    if (name != null && status != null && createdTime != null) {
                        containers.add(new Container(name, status, createdTime));
                    }
                    name = status = createdTime = null;
                }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error loading containers: " + e.getMessage());
        }
        return containers;
    }

    // Save history
    public static void saveHistory(List<String> history) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(HISTORY_FILE))) {
            writer.println("[");
            for (int i = 0; i < history.size(); i++) {
                writer.print("  \"" + history.get(i).replace("\"", "\\\"") + "\"");
                if (i < history.size() - 1) writer.println(",");
                else writer.println();
            }
            writer.println("]");
        } catch (IOException e) {
            System.out.println("⚠️ Error saving history: " + e.getMessage());
        }
    }

    // Load history
    public static List<String> loadHistory() {
        List<String> history = new ArrayList<>();
        File file = new File(HISTORY_FILE);
        if (!file.exists()) return history;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("\"")) {
                    history.add(line.replace("\"", "").replace(",", ""));
                }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error loading history: " + e.getMessage());
        }
        return history;
    }
}
