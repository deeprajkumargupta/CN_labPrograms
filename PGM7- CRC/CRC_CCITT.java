import java.util.Scanner; 
public class CRC_CCITT { 
    // CRC-CCITT polynomial 
    static final int POLY = 0x1021; 
    public static int computeCRC(byte[] data) { 
        int crc = 0xFFFF;   // Initial value 
        for (byte b : data) { 
            crc ^= (b << 8); 
            for (int i = 0; i < 8; i++) { 
                if ((crc & 0x8000) != 0) 
                    crc = (crc << 1) ^ POLY; 
                else 
                    crc = crc << 1; 
                crc &= 0xFFFF; // Keep 16 bits 
            } 
        } 
        return crc; 
    }
     public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter the data string: "); 
        String input = sc.nextLine(); 
 
        byte[] data = input.getBytes(); 
 
        int crc = computeCRC(data); 
 
        System.out.println("CRC-CCITT (16-bit) value: " + String.format("%04X", crc)); 
 
        // Verification (receiver side) 
        byte[] received = new byte[data.length + 2]; 
        System.arraycopy(data, 0, received, 0, data.length); 
        received[data.length] = (byte) (crc >> 8); 
        received[data.length + 1] = (byte) crc; 
 
        int check = computeCRC(received); 
 
        if (check == 0) 
            System.out.println("No Error Detected in Received Data"); 
        else
            System.out.println("Error Detected in Received Data");
        sc.close(); 
    } 
} 