package com.mycontainer;

import java.io.*;
import java.util.*;

public class ContainerManager {
    private Map<String, Container> containers = new HashMap<>();
    private final String containersDir = "containers"; // root folder for all containers

    // Constructor: load containers from disk
    public ContainerManager() {
        File dir = new File(containersDir);
        if (!dir.exists()) {
            dir.mkdirs();
        } else {
            loadContainersFromDisk();
        }
    }

    // 🔹 Create new container
    public void createContainer(String name) {
        if (containers.containsKey(name)) {
            System.out.println("⚠️ Container with name '" + name + "' already exists.");
            return;
        }

        Container container = new Container(name);
        containers.put(name, container);

        // Make directory
        File containerDir = new File(containersDir, name);
        if (!containerDir.exists()) {
            containerDir.mkdirs();
        }

        saveContainer(container); // save metadata
        createLogFile(containerDir);

        System.out.println("✅ Container '" + name + "' created with filesystem scaffolding.");
    }

    // 🔹 Remove container
    public void removeContainer(String name) {
        Container container = containers.remove(name);
        if (container == null) {
            System.out.println("❌ Container '" + name + "' not found.");
            return;
        }

        File containerDir = new File(containersDir, name);
        if (containerDir.exists()) {
            deleteDirectory(containerDir);
        }

        System.out.println("🗑️ Container '" + name + "' removed.");
    }

    // 🔹 List containers
    public void listContainers() {
        if (containers.isEmpty()) {
            System.out.println("(no containers)");
            return;
        }
        System.out.println("📦 Containers:");
        for (Container container : containers.values()) {
            System.out.println("- " + container.getName() + " (" + container.getStatus() + ")");
        }
    }

    // 🔹 Start container
    public void startContainer(String name) {
        Container container = containers.get(name);
        if (container == null) {
            System.out.println("❌ Container '" + name + "' not found.");
            return;
        }
        if (container.getStatus().equals("running")) {
            System.out.println("⚠️ Container '" + name + "' is already running.");
        } else {
            container.setStatus("running");
            saveContainer(container);
            System.out.println("▶️ Container '" + name + "' started.");
        }
    }

    // 🔹 Stop container
    public void stopContainer(String name) {
        Container container = containers.get(name);
        if (container == null) {
            System.out.println("❌ Container '" + name + "' not found.");
            return;
        }
        if (container.getStatus().equals("stopped")) {
            System.out.println("⚠️ Container '" + name + "' is already stopped.");
        } else {
            container.setStatus("stopped");
            saveContainer(container);
            System.out.println("⏹️ Container '" + name + "' stopped.");
        }
    }

    // 🔹 Execute command in container
    public void execContainer(String name, String... command) {
        Container container = containers.get(name);
        if (container == null) {
            System.out.println("❌ Container '" + name + "' not found.");
            return;
        }

        File containerDir = new File(containersDir, name);
        File logFile = new File(containerDir, "logs.txt");

        try {
            ProcessBuilder pb = new ProcessBuilder(command);
            pb.redirectOutput(ProcessBuilder.Redirect.appendTo(logFile));
            pb.redirectError(ProcessBuilder.Redirect.appendTo(logFile));

            Process process = pb.start();
            container.setStatus("running");
            saveContainer(container);

            System.out.println("▶️ Executing in container '" + name + "': " + String.join(" ", command));

            new Thread(() -> {
                try {
                    process.waitFor();
                    container.setStatus("stopped");
                    saveContainer(container);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();

        } catch (IOException e) {
            System.out.println("❌ Failed to run command: " + e.getMessage());
        }
    }

    // 🔹 Show logs
    public void showLogs(String name) {
        Container container = containers.get(name);
        if (container == null) {
            System.out.println("❌ Container '" + name + "' not found.");
            return;
        }

        File logFile = new File(containersDir + "/" + name, "logs.txt");
        if (!logFile.exists()) {
            System.out.println("⚠️ No logs found for container '" + name + "'.");
            return;
        }

        try (Scanner reader = new Scanner(logFile)) {
            System.out.println("📜 Logs for container '" + name + "':");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }
        } catch (IOException e) {
            System.out.println("❌ Failed to read logs: " + e.getMessage());
        }
    }

    // ==================== Helper Methods ====================

    // Save container metadata to meta.properties
    private void saveContainer(Container container) {
        File containerDir = new File(containersDir, container.getName());
        File metaFile = new File(containerDir, "meta.properties");

        try (FileWriter writer = new FileWriter(metaFile)) {
            Properties props = new Properties();
            props.setProperty("name", container.getName());
            props.setProperty("id", container.getId());
            props.setProperty("status", container.getStatus());
            props.setProperty("createdAt", container.getCreatedAt().toString());
            props.store(writer, "Container Metadata");
        } catch (IOException e) {
            System.out.println("❌ Failed to write meta.properties: " + e.getMessage());
        }
    }

    // Load all containers at startup
    private void loadContainersFromDisk() {
        File dir = new File(containersDir);
        File[] files = dir.listFiles(File::isDirectory);
        if (files == null) return;

        for (File containerDir : files) {
            File metaFile = new File(containerDir, "meta.properties");
            if (metaFile.exists()) {
                try (FileReader reader = new FileReader(metaFile)) {
                    Properties props = new Properties();
                    props.load(reader);

                    String name = props.getProperty("name");
                    String status = props.getProperty("status");
                    String createdAt = props.getProperty("createdAt");

                    Container container = new Container(name, status, createdAt);
                    containers.put(name, container);
                } catch (IOException e) {
                    System.out.println("❌ Failed to load container from " + metaFile.getName());
                }
            }
        }
    }

    // Delete directory recursively
    private void deleteDirectory(File dir) {
        File[] files = dir.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isDirectory()) deleteDirectory(f);
                else f.delete();
            }
        }
        dir.delete();
    }

    // Create empty logs.txt
    private void createLogFile(File containerDir) {
        File logFile = new File(containerDir, "logs.txt");
        try {
            if (!logFile.exists()) logFile.createNewFile();
        } catch (IOException e) {
            System.out.println("❌ Failed to create logs.txt: " + e.getMessage());
        }
    }
}