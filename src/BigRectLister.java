import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class BigRectLister {
    public static void main(String[] args) {

        ArrayList<Rectangle> rectangles = new ArrayList<>();
        Random rnd = new Random();

        System.out.println("List of all rectangles:");
        for (int i = 0; i < 10; i++) {
            int width = rnd.nextInt(10) + 1;
            int height = rnd.nextInt(10) + 1;
            Rectangle rect = new Rectangle(width, height);
            rectangles.add(rect);
            double perimenter = 2 * (rect.getWidth() + rect.getHeight());
            System.out.println("Rectangle " + (i+1) + ": " + rect.toString() + " | perimenter = " + perimenter);
        }

        Filter bigRectFilter = new BigRectangleFilter();

        System.out.println("\nRectangles with a perimenter greater than 10:");
        System.out.println("--------------------------------------------");

        for (Rectangle rect :  rectangles) {
            if(bigRectFilter.accept(rect)) {
                System.out.println(rect.toString());
            }
        }
    }
}
