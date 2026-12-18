import java.util.ArrayList;
import java.util.Scanner;
class Disaster {
 private int id;
 private String type;
 private String location;
 private int severity;
 private String status;
 Disaster(int id, String type, String location, int severity) {
 this.id = id;
 this.type = type;
 this.location = location;
 this.severity = severity;
 this.status = "Reported";
 }
 int getId() {
 return id;
 }
 void setStatus(String status) {
 this.status = status;
 }
 @Override
 public String toString() {
 return id + " | " + type + " | " + location + " | "
 + "severity " + severity + " | " + status;
 }
}
public class DisasterManagementSystem {
 static ArrayList<Disaster> disasters = new ArrayList<>();
 static Scanner sc = new Scanner(System.in);
 public static void main(String[] args) {
 int choice;
 do {
 System.out.println("\n1. Report 2. View 3. Update 4. Exit");
 choice = readInt("Choice: ");
 switch (choice) {
 case 1:
 report();
 break;
 case 2:
 view();
 break;
 case 3:
 update();
 break;
 case 4:
 System.out.println("Goodbye!");
 break;
 default:
 System.out.println("Invalid choice.");
 }
 } while (choice != 4);
 }
 static String readText(String prompt) {
 System.out.print(prompt);
 return sc.nextLine().trim(); 
}
static int readInt(String prompt) {
 while (true) {
 try {
 return Integer.parseInt(readText(prompt));
 } catch (NumberFormatException e) {
 System.out.println("Please enter a number.");
 }
 }
 }
 // ----- Added: these 3 methods were not in the photo -----
 static void report() {
 String type = readText("Type: ");
 String location = readText("Location: ");
 int severity = readInt("Severity (1-5): ");
 while (severity < 1 || severity > 5) {
 severity = readInt("Enter severity from 1 to 5: ");
 }
 Disaster d = new Disaster(disasters.size() + 1, type, location, severity);
 disasters.add(d);
 System.out.println("Disaster reported with ID " + d.getId());
 }
 static void view() {
 if (disasters.isEmpty()) {
 System.out.println("No disasters reported.");
 return;
 }
 for (Disaster d : disasters) {
 System.out.println(d);
 }
 }
 static void update() {
 int id = readInt("Enter disaster ID: ");
 for (Disaster d : disasters) {
 if (d.getId() == id) {
 d.setStatus(readText("New status: "));
 System.out.println("Status updated.");
 return;
 }
 }
 System.out.println("ID not found.");
 }
}
