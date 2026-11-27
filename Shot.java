import java.awt.EventQueue;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Window;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/** Captures the on-screen pixels of a window into a PNG (read-only use of java.awt.Robot). */
public final class Shot {
    private Shot() { }
    public static void take(Window w, String file) {
        try {
            EventQueue.invokeAndWait(() -> { w.toFront(); w.repaint(); });
            Thread.sleep(700);                                     // let the window manager draw it
            Rectangle r = w.getBounds();
            BufferedImage img = new Robot().createScreenCapture(r);
            File f = new File(file);
            if (f.getParentFile() != null) f.getParentFile().mkdirs();
            ImageIO.write(img, "png", f);
            System.out.println("[screenshot] " + file + " (" + r.width + "x" + r.height + ")");
        } catch (Exception e) {
            System.out.println("[screenshot FAILED] " + file + ": " + e);
        }
    }
    public static void pause(long ms) { try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }
    public static void onEdt(Runnable r) { try { EventQueue.invokeAndWait(r); } catch (Exception e) { throw new RuntimeException(e); } }
}
