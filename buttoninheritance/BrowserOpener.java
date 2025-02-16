package buttoninheritance;

import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;

public class BrowserOpener {
    public static void openURL(String url) {
        if (Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI(url));
            } catch (IOException | URISyntaxException e) {
                ErrorDialog.showError("Failed to open the URL: " + url);
                e.printStackTrace(System.out);
            }
        } else {
            ErrorDialog.showError("Desktop is not supported on this platform.");
            System.out.println("Desktop is not supported on this platform.");
        }
    }
}
//.