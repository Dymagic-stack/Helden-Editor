import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CharakterClient {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String serverIp = "10.23.0.12"; 
        int port = 8080;

        while (true) {
            System.out.println("\n--- HELDEN-DATENBANK ---");
            System.out.println("1) Liste | 2) Neu | 5) Performance-Check (QBE/NQ/SODA) | 6) Exit");
            System.out.print("Wahl: ");
            String wahl = sc.nextLine();
            if (wahl.equals("6")) break;

            try (Socket s = new Socket(serverIp, port);
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                
                if (wahl.equals("1")) {
                    out.println("LIST");
                    String line;
                    while ((line = in.readLine()) != null) System.out.println(" > " + line);
                } 
                else if (wahl.equals("5")) {
                    System.out.println("\nModus wählen: A (QBE), B (NQ), C (SODA)");
                    String mode = sc.nextLine().toUpperCase();
                    System.out.print("Name suchen: ");
                    String name = sc.nextLine();
                    
                    out.println("FIND:" + mode + ":" + name);
                    
                    String response;
                    while ((response = in.readLine()) != null) {
                        System.out.println("SERVER-ANTWORT: " + response);
                    }
                }
                // ... (Restliche Logik für ADD/UP/DEL) ...
            } catch (IOException e) { System.out.println("Fehler: " + e.getMessage()); break; }
        }
    }
}
