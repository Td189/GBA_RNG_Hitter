import java.awt.Robot;
import java.awt.event.KeyEvent;

public class KeyShortcuts {
    public static void softReset(Robot robot) {

        // The best way to do this is by holding three of the buttons (all of them
        // except A, for example) and then tapping the last button when the timer
        // reaches zero.

        // Press all keys
        robot.keyPress(KeyEvent.VK_Z);
        robot.keyPress(KeyEvent.VK_X);
        robot.keyPress(KeyEvent.VK_COMMA);
        robot.keyPress(KeyEvent.VK_PERIOD);

        // Small hold duration
        robot.delay(50);

        // Release all keys
        robot.keyRelease(KeyEvent.VK_Z);
        robot.keyRelease(KeyEvent.VK_X);
        robot.keyRelease(KeyEvent.VK_COMMA);
        robot.keyRelease(KeyEvent.VK_PERIOD);

    }
}
