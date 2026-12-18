package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Shape {
    private final ArrayList<Point> points;

    public Shape() {
        this.points = new ArrayList<>();
    }

    public void addPoint(Point point) {
        if (point == null) {
            throw new IllegalArgumentException("Point cannot be null");
        }
        points.add(point);
    }

    public List<Point> getPoints() {
        return Collections.unmodifiableList(points);
    }

    private double[] getSideLengths() {
        int size = points.size();
        if (size < 2) {
            return new double[0];
        }
        if (size == 2) {
            return new double[]{points.get(0).distance(points.get(1))};
        }

        double[] sides = new double[size];
        for (int i = 0; i < size; i++) {
            Point current = points.get(i);
            Point next = points.get((i + 1) % size);
            sides[i] = current.distance(next);
        }
        return sides;
    }

    public double calculatePerimeter() {
        double perimeter = 0.0;
        for (double side : getSideLengths()) {
            perimeter += side;
        }
        return perimeter;
    }

    public double getAverageSide() {
        int size = points.size();
        if (size < 2) {
            return 0.0;
        }
        int sideCount = (size == 2) ? 1 : size;
        return calculatePerimeter() / sideCount;
    }

    public double getLongestSide() {
        double longest = 0.0;
        for (double side : getSideLengths()) {
            if (side > longest) {
                longest = side;
            }
        }
        return longest;
    }

    public double getLongest() {
        return getLongestSide();
    }
}
