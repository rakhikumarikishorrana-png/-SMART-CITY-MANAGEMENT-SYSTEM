package com.Dec9;
import java.util.Scanner;

class Citizen {
    int id;
    String name;
    String address;
    String phone;

    Citizen(int id, String name, String address, String phone) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    void display() {
        System.out.println("\nCitizen ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phone);
    }
}

class Complaint {
    int complaintId;
    int citizenId;
    String category;
    String description;
    String status;

    Complaint(int complaintId, int citizenId, String category, String description) {
        this.complaintId = complaintId;
        this.citizenId = citizenId;
        this.category = category;
        this.description = description;
        this.status = "Pending";
    }

    void display() {
        System.out.println("\nComplaint ID: " + complaintId);
        System.out.println("Citizen ID: " + citizenId);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
    }
}

class Bill {
    int billId;
    int citizenId;
    String billType;
    double amount;
    boolean paid;

    Bill(int billId, int citizenId, String billType, double amount) {
        this.billId = billId;
        this.citizenId = citizenId;
        this.billType = billType;
        this.amount = amount;
        this.paid = false;
    }

    void display() {
        System.out.println("\nBill ID: " + billId);
        System.out.println("Citizen ID: " + citizenId);
        System.out.println("Bill Type: " + billType);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Status: " + (paid ? "Paid" : "Pending"));
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);

    static Citizen[] citizens = new Citizen[100];
    static Complaint[] complaints = new Complaint[100];
    static Bill[] bills = new Bill[100];

    static int citizenCount = 0;
    static int complaintCount = 0;
    static int billCount = 0;

    static int nextCitizenId = 1001;
    static int nextComplaintId = 501;
    static int nextBillId = 201;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   SMART CITY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Citizen Registration");
            System.out.println("2. View All Citizens");
            System.out.println("3. Generate Electricity Bill");
            System.out.println("4. Generate Water Bill");
            System.out.println("5. Register Complaint");
            System.out.println("6. Track Complaint");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerCitizen();
                    break;

                case 2:
                    displayCitizens();
                    break;

                case 3:
                    generateBill("Electricity");
                    break;

                case 4:
                    generateBill("Water");
                    break;

                case 5:
                    registerComplaint();
                    break;

                case 6:
                    trackComplaint();
                    break;

                case 7:
                    System.out.println("Thank you for using Smart City Management System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    static void registerCitizen() {

        if (citizenCount >= citizens.length) {
            System.out.println("Citizen storage is full!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        if (name.trim().isEmpty() || address.trim().isEmpty()
                || !phone.matches("[0-9]{10}")) {
            System.out.println("Invalid details!");
            return;
        }

        citizens[citizenCount] =
            new Citizen(nextCitizenId, name, address, phone);

        System.out.println("Registration Successful!");
        System.out.println("Your Citizen ID: " + nextCitizenId);

        citizenCount++;
        nextCitizenId++;
    }

    static void displayCitizens() {

        if (citizenCount == 0) {
            System.out.println("No citizens registered!");
            return;
        }

        for (int i = 0; i < citizenCount; i++) {
            citizens[i].display();
        }
    }

    static boolean citizenExists(int id) {

        for (int i = 0; i < citizenCount; i++) {
            if (citizens[i].id == id) {
                return true;
            }
        }

        return false;
    }

    static void generateBill(String type) {

        if (billCount >= bills.length) {
            System.out.println("Bill storage is full!");
            return;
        }

        System.out.print("Enter Citizen ID: ");
        int id = sc.nextInt();

        if (!citizenExists(id)) {
            System.out.println("Citizen not found!");
            return;
        }

        System.out.print("Enter " + type + " Units: ");
        double units = sc.nextDouble();

        if (units <= 0) {
            System.out.println("Invalid units!");
            return;
        }

        double rate;

        if (type.equals("Electricity")) {
            rate = 7.0;
        } else {
            rate = 5.0;
        }

        double amount = units * rate;

        bills[billCount] =
            new Bill(nextBillId, id, type, amount);

        System.out.println("\nBill Generated Successfully!");
        bills[billCount].display();

        billCount++;
        nextBillId++;
    }

    static void registerComplaint() {

        if (complaintCount >= complaints.length) {
            System.out.println("Complaint storage is full!");
            return;
        }

        System.out.print("Enter Citizen ID: ");
        int id = sc.nextInt();

        if (!citizenExists(id)) {
            System.out.println("Citizen not found!");
            return;
        }

        sc.nextLine();

        System.out.println("\nSelect Complaint Category:");
        System.out.println("1. Electricity");
        System.out.println("2. Water Supply");
        System.out.println("3. Road Maintenance");
        System.out.println("4. Garbage Collection");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String category;

        switch (choice) {
            case 1:
                category = "Electricity";
                break;

            case 2:
                category = "Water Supply";
                break;

            case 3:
                category = "Road Maintenance";
                break;

            case 4:
                category = "Garbage Collection";
                break;

            default:
                System.out.println("Invalid category!");
                return;
        }

        System.out.print("Enter Complaint Description: ");
        String description = sc.nextLine();

        complaints[complaintCount] =
            new Complaint(nextComplaintId, id, category, description);

        System.out.println("\nComplaint Registered Successfully!");
        System.out.println("Complaint ID: " + nextComplaintId);

        complaintCount++;
        nextComplaintId++;
    }

    static void trackComplaint() {

        System.out.print("Enter Complaint ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < complaintCount; i++) {

            if (complaints[i].complaintId == id) {
                complaints[i].display();
                return;
            }
        }

        System.out.println("Complaint Not Found!");
    }
}
