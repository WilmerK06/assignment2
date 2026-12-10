import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    private CarModel model;
    private BufferedImage volvoImage;
    private BufferedImage saabImage;


    // TODO: Make this general for all cars
    //void moveit(int volvoX, int volvoY, int saabX, int saabY) {
       // volvoPoint.x = volvoX;
       // volvoPoint.y = volvoY;
       // saabPoint.x = saabX;
       // saabPoint.y = saabY;
    //}

    // Initializes the panel and reads the images
    public DrawPanel(CarModel model, int x, int y) {
        this.model = model;

        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);

        try {
            volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
            saabImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(Car car:model.getCars()){
            BufferedImage image = null;
            if(car instanceof Volvo240){
                image = volvoImage;
            }
            else if (car instanceof  Saab95){
                image = saabImage;
            }
            if (image != null){
                g.drawImage(image,
                        (int)car.getPoint().x,
                        (int)car.getPoint().y,
                        null
                );
            }
        }

    }
}
