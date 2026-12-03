package org.cryptochatbotxxx.ui.gui;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GuiNotifications 
{
    private final Stage stage;
    private final Image baseIcon;
    private final Image notificationsIcon;

    public GuiNotifications(Stage stage, Image baseIcon) 
    {
        this.stage = stage;
        this.baseIcon = baseIcon;
        this.notificationsIcon = createBadgedIcon(baseIcon);

        this.stage.getIcons().setAll(baseIcon);
    }

    public void showNotificationBadge(boolean show) 
    {
        if (!show) {
            this.stage.getIcons().setAll(baseIcon);
        } else {
            this.stage.getIcons().setAll(notificationsIcon);
        }
    }

    private Image createBadgedIcon(Image source) {
        int width = (int) source.getWidth();
        int height = (int) source.getHeight();

        if (width <= 0 || height <= 0) {
            return source;
        }

        WritableImage output = new WritableImage(width, height);
        PixelReader reader = source.getPixelReader();
        PixelWriter writer = output.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                writer.setColor(x, y, reader.getColor(x, y));
            }
        }

        double radius = width * 0.22;
        double borderWidth = width * 0.04;
        double centerX = width - radius;
        double centerY = height - radius;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                double dx = x - centerX;
                double dy = y - centerY;
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance <= radius - borderWidth) {
                    writer.setColor(x, y, Color.RED);
                } else if (distance <= radius) {
                    writer.setColor(x, y, Color.WHITE);
                }
            }
        }

        return output;
    }
}