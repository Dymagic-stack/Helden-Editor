import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CharakterClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String serverIp = "10.23.0.12"; 
        int port = 8080;

        while (true) {
            System.out.println("\n--- HELDEN-EDITOR ---");
            System.out.println("1) Liste aller Helden");
            System.out.println("2) Neuen Helden erstellen");
            System.out.println("3) Level-Up fuer einen Helden");
            System.out.println("4) Helden loeschen");
            System.out.println("5) Programm beenden");
            System.out.print("Deine Wahl: ");
            String wahl = sc.nextLine();
            
            if (wahl.equals("5")) break;

            try (Socket s = new Socket(serverIp, port);
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                
                if (wahl.equals("1")) {
                    out.println("LIST");
                    String line;
                    while ((line = in.readLine()) != null) {
                        System.out.println(" > " + line);
                    }
                } 
                else if (wahl.equals("2")) {
                    System.out.print("Name: "); String n = sc.nextLine();
                    System.out.print("Klasse: "); String k = sc.nextLine();
                    out.println("ADD:" + n + ":" + k);
                    System.out.println("Server sagt: " + in.readLine());
                } 
                else if (wahl.equals("3")) {
                    System.out.print("Name für Level-Up: "); String n = sc.nextLine();
                    System.out.print("Klasse zur Bestätigung: "); String k = sc.nextLine();
                    out.println("UP:" + n + ":" + k);
                    System.out.println("Server sagt: " + in.readLine());
                }
                else if (wahl.equals("4")) {
                    System.out.print("Name des zu löschenden Helden: "); String n = sc.nextLine();
                    System.out.print("Klasse: "); String k = sc.nextLine();
                    out.println("DEL:" + n + ":" + k);
                    System.out.println("Server sagt: " + in.readLine());
                }
            } catch (IOException e) {
                System.out.println("Verbindungsfehler: " + e.getMessage());
                break;
            }
        }
        System.out.println("Programm beendet.");
    }
}
