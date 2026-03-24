import java.io.*;
import java.net.*;
import java.util.Scanner;

public class CharakterClient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) Liste | 2) Neu | 3) Beenden");
            String wahl = sc.nextLine();
            if (wahl.equals("3")) break;

            try (Socket s = new Socket("localhost", 8080);
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                
                if (wahl.equals("1")) {
                    out.println("LIST");
                    String line;
                    while ((line = in.readLine()) != null) System.out.println(line);
                } else if (wahl.equals("2")) {
                    System.out.print("Name: "); String n = sc.nextLine();
                    System.out.print("Klasse: "); String k = sc.nextLine();
                    out.println("ADD:" + n + ":" + k);
                    System.out.println(in.readLine());
                }
            }
        }
    }
}
