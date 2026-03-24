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
            System.out.println("1) Liste | 2) Neu | 3) Level-Up | 4) Loeschen | 5) Performance-Check | 6) Exit");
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
                else if (wahl.equals("2")) {
                    System.out.print("Name des neuen Helden: "); String n = sc.nextLine();
                    System.out.print("Klasse (Krieger/Magier...): "); String k = sc.nextLine();
                    out.println("ADD:" + n + ":" + k);
                    System.out.println("Server: " + in.readLine());
                }
                else if (wahl.equals("3")) {
                    System.out.print("Name für Level-Up: "); String n = sc.nextLine();
                    System.out.print("Klasse zur Bestätigung: "); String k = sc.nextLine();
                    out.println("UP:" + n + ":" + k);
                    System.out.println("Server: " + in.readLine());
                }
                else if (wahl.equals("4")) {
                    System.out.print("Name zum Löschen: "); String n = sc.nextLine();
                    System.out.print("Klasse zur Bestätigung: "); String k = sc.nextLine();
                    out.println("DEL:" + n + ":" + k);
                    System.out.println("Server: " + in.readLine());
                }
                else if (wahl.equals("5")) {
                    System.out.println("Modus: A (QBE), B (NQ), C (SODA)");
                    String mode = sc.nextLine().toUpperCase();
                    System.out.print("Name suchen: "); String name = sc.nextLine();
                    out.println("FIND:" + mode + ":" + name);
                    String res;
                    while ((res = in.readLine()) != null) System.out.println("Res: " + res);
                }
            } catch (IOException e) {
                System.out.println("Verbindung zum Server (10.23.0.12) fehlgeschlagen!");
                break;
            }
        }
    }
}
