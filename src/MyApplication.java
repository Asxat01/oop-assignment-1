import models.Point;
import models.Shape;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/source");
        Shape shape = new Shape();

        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNext()) {
                String xToken = sc.next().replace(',', '.');
                if (!sc.hasNext()) {
                    throw new IllegalArgumentException(
                            "Incomplete coordinate pair in source file for x = " + xToken
                    );
                }
                String yToken = sc.next().replace(',', '.');

                double x = Double.parseDouble(xToken);
                double y = Double.parseDouble(yToken);

                Point point = new Point(x, y);
                shape.addPoint(point);
            }
        }

        System.out.println("Points: " + shape.getPoints());
        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Average side: " + shape.getAverageSide());
        System.out.println("Longest side: " + shape.getLongestSide());
    }
}
