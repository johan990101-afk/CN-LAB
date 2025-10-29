import java.util.Scanner;

public class Leaky {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter bucket size (in packets): ");
        int bucketSize = sc.nextInt();

        System.out.print("Enter the output rate (packets per second): ");
        int outputRate = sc.nextInt();

        System.out.print("Enter the number of incoming packets: ");
        int n = sc.nextInt();

        int[] packets = new int[n];
        System.out.println("Enter the size of each incoming packet (in packets):");
        for (int i = 0; i < n; i++) {
            packets[i] = sc.nextInt();
        }

        int stored = 0;

        System.out.println("\nTime\tIncoming\tStored(before)\tStored(after)\tSent\tDropped\tRemaining");
        System.out.println("----------------------------------------------------------------------------------------");

        for (int i = 0; i < n; i++) {
            int incoming = packets[i];
            int storedBefore = stored; // stored before new packet arrives
            int dropped = 0;

            // Add incoming packets
            if (incoming + stored > bucketSize) {
                dropped = (incoming + stored) - bucketSize;
                stored = bucketSize;
            } else {
                stored += incoming;
            }

            int storedAfter = stored; // after arrival, before sending

            // Send packets at output rate
            int sent = Math.min(outputRate, stored);
            stored -= sent;

            // Print the line
            System.out.printf("%d\t%d\t\t%d\t\t%d\t\t%d\t%d\t%d%n",
                    (i + 1), incoming, storedBefore, storedAfter, sent, dropped, stored);
        }

        // After last input, drain remaining packets
        int time = n + 1;
        while (stored > 0) {
            int storedBefore = stored;
            int sent = Math.min(outputRate, stored);
            stored -= sent;
            System.out.printf("%d\t0\t\t%d\t\t%d\t\t%d\t%d\t%d%n",
                    time, storedBefore, storedBefore, sent, 0, stored);
            time++;
        }

        sc.close();
    }
}

