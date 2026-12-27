import java.io.*; 
import java.net.*; 
public class FileServer { 
    public static void main(String[] args) {
        try { 
            ServerSocket serverSocket = new ServerSocket(5000); 
            System.out.println("Server started. Waiting for client..."); 
 
            Socket socket = serverSocket.accept(); 
            System.out.println("Client connected."); 
 
            DataInputStream in = new DataInputStream(socket.getInputStream()); 
            DataOutputStream out = new DataOutputStream(socket.getOutputStream()); 
 
            String fileName = in.readUTF(); 
            System.out.println("Requested file: " + fileName); 
 
            File file = new File(fileName); 
 
            if (file.exists()) { 
                out.writeUTF("FOUND"); 
 
                BufferedReader br = new BufferedReader(new FileReader(file)); 
                String line; 
 
                while ((line = br.readLine()) != null) { 
                    out.writeUTF(line); 
                } 
 
                out.writeUTF("EOF"); 
                br.close(); 
            } else { 
                out.writeUTF("NOTFOUND");
            } 
 
            socket.close(); 
            serverSocket.close(); 
 
        } catch (Exception e) { 
            System.out.println(e); 
        } 
    } 
}