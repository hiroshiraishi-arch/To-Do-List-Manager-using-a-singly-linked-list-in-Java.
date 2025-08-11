/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.todolistmanager;

/**
 *
 * @author Owner
 */
import java.util.Scanner;

public class ToDoListManager {

    // Diri Mao ning Node Class
    static class TaskNode {
        String title;
        TaskNode next;

        public TaskNode(String title) {
            this.title = title;
            this.next = null;
        }
    }

    // Kani diri mao ni siya ang Linked List Class
    static class ToDoList {
        private TaskNode head;

        public void addTask(String title) {
            TaskNode newNode = new TaskNode(title);
            if (head == null) {
                head = newNode;
            } else {
                TaskNode current = head;
                while (current.next != null) {
                    current = current.next;
                }
                current.next = newNode;
            }
            System.out.println("\nTask added!");
        }

        public void deleteTask(String title) {
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }

            if (head.title.equalsIgnoreCase(title)) {
                head = head.next;
                System.out.println("Task deleted!");
                return;
            }

            TaskNode current = head;
            TaskNode previous = null;

            while (current != null && !current.title.equalsIgnoreCase(title)) {
                previous = current;
                current = current.next;
            }

            if (current == null) {
                System.out.println("Task not found.");
            } else {
                previous.next = current.next;
                System.out.println("Task deleted!");
            }
        }

        public void printTasks() {
            if (head == null) {
                System.out.println("No tasks found.");
                return;
            }

            System.out.println("Your Tasks:");
            TaskNode current = head;
            while (current != null) {
                System.out.println("- " + current.title);
                current = current.next;
            }
        }

        public boolean contains(String title) {
            TaskNode current = head;
            while (current != null) {
                if (current.title.equalsIgnoreCase(title)) {
                    return true;
                }
                current = current.next;
            }
            return false;
        }
    }

    // Mao ni ang Main Method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ToDoList list = new ToDoList();
        int choice;

        do {
            System.out.println("\n1. Add task");
            System.out.println("2. Delete task");
            System.out.println("3. View all tasks");
            System.out.println("4. Search task");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    list.addTask(title);
                    break;
                case 2:
                    System.out.print("Enter task title to delete: ");
                    String deleteTitle = scanner.nextLine();
                    list.deleteTask(deleteTitle);
                    break;
                case 3:
                    list.printTasks();
                    break;
                case 4:
                    System.out.print("Enter task title to search: ");
                    String searchTitle = scanner.nextLine();
                    if (list.contains(searchTitle)) {
                        System.out.println("Task found!");
                    } else {
                        System.out.println("Task not found.");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        scanner.close();
    }
}

