package Ирина.ООПиП;

public class Shape {
    private Point[] points;
    private Line[] lines;

    public Shape(Point[] points) {
        setPoints(points);
    }

    public Point[] getPoints() {
        return points;
    }

    public Line[] getLines() {
        return lines;
    }

    public void setPoints(Point[] points) {
        if (points == null || points.length < 2) {
            throw new IllegalArgumentException("Нужно указать минимум 2 точки.");
        }
        this.points = points;
        createLines();
    }

    private void createLines() {
        lines = new Line[points.length - 1];
        for (int i = 0; i < points.length - 1; i++) {
            lines[i] = new Line(points[i], points[i + 1]);
        }
    }

    public double calculateTotalLength() {
        double totalLength = 0.0;
        for (int i = 0; i < lines.length; i++) {
            totalLength = totalLength + lines[i].getLength();
        }
        return totalLength;
    }

    public Line findMinLine() {
        Line minLine = lines[0];
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].getLength() < minLine.getLength()) {
                minLine = lines[i];
            }
        }
        return minLine;
    }

    public Line findMaxLine() {
        Line maxLine = lines[0];
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].getLength() > maxLine.getLength()) {
                maxLine = lines[i];
            }
        }
        return maxLine;
    }
    
    public double calculateSumOfLines() {
        double sum = 0.0;
        for (int i = 0; i < lines.length; i++) {
            sum = sum + lines[i].getLength();
        }
        return sum;
    }
}
