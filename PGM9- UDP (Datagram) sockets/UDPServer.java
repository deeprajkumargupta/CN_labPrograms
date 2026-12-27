import java.net.*; 
import java.util.Scanner; 
 
public class UDPServer { 
    public static void main(String[] args) { 
        try { 
            DatagramSocket serverSocket = new DatagramSocket(4000); 
            Scanner sc = new Scanner(System.in); 
 
            System.out.println("UDP Server started..."); 
            System.out.println("Type messages to send (type 'exit' to stop)"); 
 
            InetAddress clientAddress = InetAddress.getLocalHost(); 
            int clientPort = 5000; 
 
            while (true) { 
                String msg = sc.nextLine(); 
 
                byte[] sendData = msg.getBytes(); 
                DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, clientAddress, clientPort); 
 
                serverSocket.send(sendPacket);
                if (msg.equalsIgnoreCase("exit")) 
                    break; 
            } 
 
            serverSocket.close(); 
            sc.close(); 
 
        } catch (Exception e) { 
            System.out.println(e); 
        } 
    } 
} 