package com.mycontainer;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("🚀 Welcome to JavaContainer CLI with Persistence!");

        ContainerManager manager = new ContainerManager();
        CommandHistory history = new CommandHistory();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("mycontainer> ");
            String command = scanner.nextLine().trim();
            history.addCommand(command);

            if (command.equals("exit")) {
                System.out.println("👋 Exiting...");
                break;
            } else if (command.startsWith("create ")) {
                manager.createContainer(command.split(" ")[1]);
            } else if (command.equals("list")) {
                manager.listContainers();
            } else if (command.startsWith("remove ")) {
                manager.removeContainer(command.split(" ")[1]);
            } else if (command.startsWith("start ")) {
                manager.startContainer(command.split(" ")[1]);
            } else if (command.startsWith("stop ")) {
                manager.stopContainer(command.split(" ")[1]);
            } else if (command.equals("history")) {
                history.showHistory();
            } else {
                System.out.println("⚠️ Unknown command");
            }
        }
    }
}
