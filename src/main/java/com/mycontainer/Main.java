package com.mycontainer;

import java.util.Scanner;

public class Main {
    private static void handleCommand(String command, ContainerManager manager, CommandHistory history) {
    if (command.equals("exit")) {
        System.out.println("👋 Exiting...");
        System.exit(0);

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

    } else if (command.startsWith("history --last ")) {
        try {
            int n = Integer.parseInt(command.split(" ")[2]);
            history.showLast(n);
        } catch (NumberFormatException e) {
            System.out.println("⚠️ Invalid number. Usage: history --last <n>");
        }

    } else if (command.startsWith("history --grep ")) {
        String keyword = command.substring("history --grep ".length());
        history.search(keyword);

    } else if (command.startsWith("exec ")) {
        String[] parts = command.split(" ");
        if (parts.length < 3) {
            System.out.println("Usage: exec <container> <command>");
        } else {
            String name = parts[1];
            String[] cmdArgs = new String[parts.length - 2];
            System.arraycopy(parts, 2, cmdArgs, 0, parts.length - 2);
            manager.execContainer(name, cmdArgs);
        }

    } else {
        System.out.println("⚠️ Unknown command");
    }
}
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

} else if (command.startsWith("history --last ")) {
    try {
        int n = Integer.parseInt(command.split(" ")[2]);
        history.showLast(n);
    } catch (NumberFormatException e) {
        System.out.println("⚠️ Invalid number. Usage: history --last <n>");
    }

} else if (command.startsWith("history --grep ")) {
    String keyword = command.substring("history --grep ".length());
    history.search(keyword);
} else if (command.startsWith("exec ")) {
                // Example: exec myapp echo Hello
                String[] parts = command.split(" ");
                if (parts.length < 3) {
                    System.out.println("Usage: exec <container> <command>");
                } else {
                    String name = parts[1];
                    String[] cmdArgs = new String[parts.length - 2];
                    System.arraycopy(parts, 2, cmdArgs, 0, parts.length - 2);
                    manager.execContainer(name, cmdArgs);
                }

            }else if (command.startsWith("logs ")) {
    manager.showLogs(command.split(" ")[1]);
}else if (command.startsWith("!")) {
    try {
        int index = Integer.parseInt(command.substring(1));
        String oldCommand = history.getCommand(index);
        if (oldCommand == null) {
            System.out.println("⚠️ No such history entry: !" + index);
        } else if (command.equals("!!")) {
    String lastCommand = history.getCommand(history.size()); // last entry
    if (lastCommand == null) {
        System.out.println("⚠️ No previous command to run.");
    } else {
        System.out.println("🔁 Re-running last command: " + lastCommand);
        history.addCommand(lastCommand);
        handleCommand(lastCommand, manager, history);
    }
}else {
            System.out.println("🔁 Re-running command #" + index + ": " + oldCommand);
            // Re-run it by injecting into loop
            history.addCommand(oldCommand);
            handleCommand(oldCommand, manager, history);
        }
    } catch (NumberFormatException e) {
        System.out.println("⚠️ Invalid history reference. Use !<number>");
    }
}
 else {
                System.out.println("⚠️ Unknown command");
            }
        }

        scanner.close();
    }
}