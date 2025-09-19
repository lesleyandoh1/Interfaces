import java.awt.*;

public class BigRectangleFilter implements Filter {

    @Override
    public boolean accept(Object x) {

        if (x instanceof Rectangle) {
            Rectangle rect = (Rectangle) x;

            double perimenter = 2 * (rect.getWidth() + rect.getHeight());

            return perimenter < 10;
        }
        return false;
    }
}
