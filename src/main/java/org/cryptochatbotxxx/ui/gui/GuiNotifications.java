package org.cryptochatbotxxx.ui.gui;

import javafx.scene.SnapshotParameters;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class GuiNotifications 
{
    private final Stage stage;
    private final Image baseIcon;

    public GuiNotifications(Stage stage, Image baseIcon) 
    {
        this.stage = stage;
        this.baseIcon = baseIcon;
        this.stage.getIcons().setAll(baseIcon);
    }

    public void showNotificationBadge(boolean show) 
    {
        if (!show) {
            this.stage.getIcons().setAll(baseIcon);
        } else {
            double width = baseIcon.getWidth();
            double height = baseIcon.getHeight();

            Canvas canvas = new Canvas(width, height);
            GraphicsContext gc = canvas.getGraphicsContext2D();

            gc.drawImage(baseIcon, 0, 0);

            double badgeRadius = width * 0.22;
            double x = width - (badgeRadius * 2);
            double y = height - (badgeRadius * 2);

            gc.setFill(Color.RED);
            gc.fillOval(x, y, badgeRadius * 2, badgeRadius * 2);

            gc.setStroke(Color.WHITE);
            gc.setLineWidth(width * 0.04);
            gc.strokeOval(x, y, badgeRadius * 2, badgeRadius * 2);

            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            WritableImage badgedImage = canvas.snapshot(params, null);

            stage.getIcons().setAll(badgedImage);
        }
    }
}