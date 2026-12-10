import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;


public class Volvo240 extends Car{

    private final static double trimFactor = 1.25;
    
    public Volvo240() {
        super(4, Color.black, 100, "Volvo240");
    }
    @Override
    protected double speedFactor() {
        return this.getEnginePower() * 0.01 * trimFactor;
    }
    private BufferedImage image;

    @Override
    public BufferedImage getImage() {
        try {
            image = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        return image;
    }

}
