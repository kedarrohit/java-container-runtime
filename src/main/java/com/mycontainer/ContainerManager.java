package com.mycontainer;

import java.util.*;

public class ContainerManager {
    private List<Container> containers;

    public ContainerManager() {
        // Load containers from file at startup
        this.containers = PersistenceManager.loadContainers();
    }

    public void createContainer(String name) {
        containers.add(new Container(name));
        System.out.println("✅ Container '" + name + "' created.");
        PersistenceManager.saveContainers(containers);
    }

    public void listContainers() {
        if (containers.isEmpty()) {
            System.out.println("No containers found.");
        } else {
            containers.forEach(c -> System.out.println(c));
        }
    }

    public void removeContainer(String name) {
        containers.removeIf(c -> c.getName().equals(name));
        System.out.println("🗑️ Container '" + name + "' removed.");
        PersistenceManager.saveContainers(containers);
    }

    public void startContainer(String name) {
        for (Container c : containers) {
            if (c.getName().equals(name)) {
                c.setStatus("running");
                System.out.println("▶️ Container '" + name + "' started.");
                PersistenceManager.saveContainers(containers);
                return;
            }
        }
        System.out.println("⚠️ Container not found: " + name);
    }

    public void stopContainer(String name) {
        for (Container c : containers) {
            if (c.getName().equals(name)) {
                c.setStatus("stopped");
                System.out.println("⏹️ Container '" + name + "' stopped.");
                PersistenceManager.saveContainers(containers);
                return;
            }
        }
        System.out.println("⚠️ Container not found: " + name);
    }
}
