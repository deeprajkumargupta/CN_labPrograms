import java.io.*; 
import java.net.*; 
import java.util.Scanner; 
 
public class FileClient { 
    public static void main(String[] args) { 
        try { 
            Socket socket = new Socket("localhost", 5000); 
 
            DataInputStream in = new DataInputStream(socket.getInputStream()); 
            DataOutputStream out = new DataOutputStream(socket.getOutputStream()); 
 
            Scanner sc = new Scanner(System.in); 
            System.out.print("Enter file name: "); 
            String fileName = sc.nextLine();
            out.writeUTF(fileName); 
 
            String response = in.readUTF(); 
 
            if (response.equals("FOUND")) { 
                System.out.println("\nFile Contents:\n"); 
 
                String line; 
                while (!(line = in.readUTF()).equals("EOF")) { 
                    System.out.println(line); 
                } 
            } else { 
                System.out.println("File not found on server."); 
            } 
 
            socket.close(); 
            sc.close(); 
        } catch (Exception e) { 
            System.out.println(e); 
        } 
    } 
} 