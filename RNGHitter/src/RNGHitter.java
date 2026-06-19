import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Scanner;

public class RNGHitter {
    public static final double GBA_FPS = 59.7275;
    public static final double FRAME_TIME_MS = 1000.0 / GBA_FPS;
    public static int targetFrame = 0;

    public static void pressKey(Robot robot, int keyCode, int holdMs) {
        robot.keyPress(keyCode);
        robot.delay(holdMs);
        robot.keyRelease(keyCode);
    }

    public static void run(Robot robot, Scanner scanner, int targetFrame, int resetDelay) throws InterruptedException {
        boolean keepRunning = true;
        int calibrationOffset = 0;

        while (keepRunning) {
            //int calibrate = 0;
            // long frameDelay = Math.round(targetFrame * FRAME_TIME_MS);

            int adjustedFrame = targetFrame + calibrationOffset;
            long frameDelay = Math.round(adjustedFrame * FRAME_TIME_MS);

            System.out.println("Starting program soon...");
            Thread.sleep(resetDelay);

            KeyShortcuts.softReset(robot);

            Thread.sleep(frameDelay);

            pressKey(robot, KeyEvent.VK_X, 50);

            System.out.println("Target frame hit?");
            System.out.println("Enter:\n1 : Yes\n0 : No");
            int ans = scanner.nextInt();

            if (ans == 1) {
                System.out.println("Great! Target frame hit.");
                break;
            }

            System.out.println("Find and enter the frame hit:");
            int hitFrame = scanner.nextInt();

            System.out.println("Would you like to calibrate?");
            System.out.println("Enter:\n1 : Yes\n0 : No");
            ans = scanner.nextInt();
            
            if (ans == 1) {
                /*
                 * calibrate = Math.abs(hitFrame - targetFrame);
                 * 
                 * if (hitFrame > targetFrame) {
                 * System.out.println("You hit late.");
                 * targetFrame -= calibrate;
                 * } else if (hitFrame < targetFrame) {
                 * System.out.println("You hit early.");
                 * targetFrame += calibrate;
                 * }
                 * 
                 * if (targetFrame < 0) {
                 * targetFrame = 0;
                 * }
                 * 
                 * System.out.println("New target frame: " + targetFrame);
                 * System.out.println("Calibration adjustment: " + calibrate + " frames");
                 */

                int difference = hitFrame - targetFrame;

                if (difference > 0) {
                    System.out.println("You hit late.");
                } else if (difference < 0) {
                    System.out.println("You hit early.");
                } else {
                    System.out.println("Perfect hit.");
                }

                calibrationOffset -= difference;

                System.out.println("Calibration offset: " + calibrationOffset);
                System.out.println("Adjusted frame target: " + (targetFrame + calibrationOffset));

            }

            System.out.println("Run program again with updated frame?");
            System.out.println("Enter:\n1 : Yes\n0 : No");
            ans = scanner.nextInt();

            if (ans == 0) {
                keepRunning = false;
                System.out.println("Thanks for using the program!");
            }
        }
    }

    public static void main(String[] args) throws AWTException, InterruptedException {
        Robot robot = new Robot();
        // int targetFrame = 0;
        int resetDelay = 0;

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Please enter reset delay in milliseconds:");
            resetDelay = scanner.nextInt();

            System.out.println("Please enter the target frame:");
            RNGHitter.targetFrame = scanner.nextInt();

            run(robot, scanner, RNGHitter.targetFrame, resetDelay);
        }
    }
}