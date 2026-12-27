import java.util.Scanner;
public class SlidingWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total number of frames to be sent: ");
        int totalFrames = sc.nextInt();
        System.out.print("Enter window size: ");
        int windowSize = sc.nextInt();
        int sent = 0;
        while (sent < totalFrames) {
            System.out.println("\nSending frames:");
            // Send frames in current window
            for (int i = sent; i < sent + windowSize && i < totalFrames; i++) {
                System.out.println("Frame " + i + " sent");
            }
            System.out.print("Enter number of acknowledgements received: ");
            int ack = sc.nextInt();
            if (ack <= windowSize) {
                sent += ack;
                System.out.println("Window slides. Next frame to send: " + sent);
            } else {
                System.out.println("Invalid acknowledgement count");
            }
        }
        System.out.println("\nAll frames transmitted successfully.");
        sc.close();
    }
}