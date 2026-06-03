import java.awt.*;
import java.io.File;

public class FontUtils {
    public static Font loadRobotoFont(float size) {
        try {
            Font roboto = Font.createFont(Font.TRUETYPE_FONT, new File("Roboto-Regular.ttf"));
            GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(roboto);
            return roboto.deriveFont(size);
        } catch (Exception e) {
            return new Font("SansSerif", Font.PLAIN, (int) size);
        }
    }
}