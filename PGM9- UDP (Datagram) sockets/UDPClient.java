import java.net.*; 
 
public class UDPClient { 
    public static void main(String[] args) { 
        try { 
            DatagramSocket clientSocket = new DatagramSocket(5000); 
 
            byte[] receiveData = new byte[1024]; 
 
            System.out.println("UDP Client started..."); 
 
            while (true) { 
                DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
                clientSocket.receive(receivePacket); 
 
                String msg = new String(receivePacket.getData(), 0, receivePacket.getLength()); 
 
                if (msg.equalsIgnoreCase("exit")) { 
                    System.out.println("Server terminated communication."); 
                    break; 
                } 
 
                System.out.println("Message from Server: " + msg); 
            } 
 
            clientSocket.close(); 
 
        } catch (Exception e) { 
            System.out.println(e); 
        } 
    } 
} 