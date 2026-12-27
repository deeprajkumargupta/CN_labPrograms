import java.util.Scanner; 
 
public class LeakyBucket { 
    public static void main(String[] args) { 
        Scanner sc = new Scanner(System.in); 
 
        System.out.print("Enter bucket capacity: "); 
        int capacity = sc.nextInt(); 
 
        System.out.print("Enter output rate (packets per cycle): "); 
        int rate = sc.nextInt(); 
 
        System.out.print("Enter number of packets: "); 
        int n = sc.nextInt(); 
 
        int bucket = 0; 
 
        System.out.println("\nPacket\tIncoming\tBucket Status\tTransmitted"); 
 
        for (int i = 1; i <= n; i++) {
            System.out.print("Packet " + i + " incoming size: "); 
            int packet = sc.nextInt();

            if (packet + bucket > capacity) { 
                System.out.println(i + "\t\t" + packet + "\t\tOVERFLOW\t" + rate); 
            } else { 
                bucket += packet; 
                int transmitted = Math.min(bucket, rate); 
                bucket -= transmitted; 
 
                System.out.println(i + "\t\t" + packet + "\t\t" + bucket + "\t\t" + transmitted); 
            } 
        } 
        sc.close(); 
    } 
} 