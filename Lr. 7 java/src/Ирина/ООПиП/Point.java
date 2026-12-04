/*Создать собственный класс Shape, в котором будет храниться массив
последовательности точек и набора линий, соединяющих каждую пару
последовательно расположенных точек. Создать метод в классе, который
вычисляет общую длину линии, соединяющей все точки. Найти среди
рассчитанных линий отрезок минимальной и максимальной длины. Найти
сумму длин всех линий. Полученные результаты расчетов вывести на экран и
в файл.
 */
package Ирина.ООПиП;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double calculateDistanceTo(Point other) {
        double dx = other.x - this.x;
        double dy = other.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
