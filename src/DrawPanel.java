import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    private ArrayList<Car> cars;

    // TODO: Make this general for all cars
    //void moveit(int volvoX, int volvoY, int saabX, int saabY) {
       // volvoPoint.x = volvoX;
       // volvoPoint.y = volvoY;
       // saabPoint.x = saabX;
       // saabPoint.y = saabY;
    //}

    // Initializes the panel and reads the images
    public DrawPanel(ArrayList<Car> cars, int x, int y) {
        this.cars = cars;

        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(Car car:cars){
            g.drawImage(car.getImage(),
                    (int)car.getPoint().x,
                    (int)car.getPoint().y,
                    null
            );
        }

    }
}
