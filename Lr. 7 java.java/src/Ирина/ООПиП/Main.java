package Ирина.ООПиП;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "result.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        clearOutputFile(FILE_NAME);

        boolean isRunning = true;
        int runCounter = 1;

        while (isRunning) {
            System.out.println();
            System.out.println("----- Расчёт №" + runCounter + " -----");

            int pointCount = readPointCount(scanner);
            Point[] points = new Point[pointCount];

            for (int i = 0; i < pointCount; i++) {
                System.out.println("Введите координаты точки №" + (i + 1) + ":");
                double x = readDoubleValue(scanner, "x = ");
                double y = readDoubleValue(scanner, "y = ");
                points[i] = new Point(x, y);
            }

            Shape shape = new Shape(points);
            double totalLength = shape.calculateTotalLength();
            double sumOfLines = shape.calculateSumOfLines();
            Line minLine = shape.findMinLine();
            Line maxLine = shape.findMaxLine();

            printResultsToConsole(runCounter, shape, totalLength, sumOfLines, minLine, maxLine);

            writeResultsToFile(FILE_NAME, runCounter, shape, totalLength, minLine, maxLine);

            runCounter++;
            isRunning = askUserToContinue(scanner);
        }

        System.out.println("Работа программы завершена.");
        scanner.close();
    }

    private static int readPointCount(Scanner scanner) {
        int count = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Введите количество точек (не менее 2): ");
            if (scanner.hasNextInt()) {
                count = scanner.nextInt();
                if (count >= 2) {
                    valid = true;
                } else {
                    System.out.println("Ошибка: количество точек должно быть не меньше 2.");
                }
            } else {
                System.out.println("Ошибка: введите целое число.");
                scanner.next();
            }
        }
        return count;
    }

    private static double readDoubleValue(Scanner scanner, String prompt) {
        double value = 0.0;
        boolean valid = false;

        while (!valid) {
            System.out.print(prompt);
            String text = scanner.next().replace(',', '.');
            try {
                value = Double.parseDouble(text);
                valid = true;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число.");
            }
        }
        return value;
    }

    private static boolean askUserToContinue(Scanner scanner) {
        while (true) {
            System.out.print("Продолжить работу? (1 - продолжить, 0 - выход): ");
            String choice = scanner.next();
            if (choice.equals("1")) {
                return true;
            } else if (choice.equals("0")) {
                return false;
            } else {
                System.out.println("Введите 1 для продолжения или 0 для выхода.");
            }
        }
    }

    private static void printResultsToConsole(
            int runCounter,
            Shape shape,
            double totalLength,
            double sumOfLines,
            Line minLine,
            Line maxLine) {
        Point[] points = shape.getPoints();
        Line[] lines = shape.getLines();


        System.out.println();
        System.out.println("Результаты расчёта №" + runCounter + ":");
        System.out.println("Последовательность точек:");
        for (int i = 0; i < points.length; i++) {
            System.out.println("  Точка " + (i + 1) + ": (" + points[i].getX() + "; " + points[i].getY() + ")");
        }

        System.out.println("Линии между соседними точками:");
        for (int i = 0; i < lines.length; i++) {
            Point p1 = lines[i].getStartPoint();
            Point p2 = lines[i].getEndPoint();
            System.out.println("  Линия " + (i + 1) + ": (" + p1.getX() + "; " + p1.getY() + ") -> ("
                    + p2.getX() + "; " + p2.getY() + "), длина = " + lines[i].getLength());
        }

        System.out.println("Общая длина линии, соединяющей все точки: " + totalLength);
        System.out.println("Минимальный отрезок: (" + minLine.getStartPoint().getX() + "; "
                + minLine.getStartPoint().getY() + ") -> (" + minLine.getEndPoint().getX() + "; "
                + minLine.getEndPoint().getY() + "), длина = " + minLine.getLength());
        System.out.println("Максимальный отрезок: (" + maxLine.getStartPoint().getX() + "; "
                + maxLine.getStartPoint().getY() + ") -> (" + maxLine.getEndPoint().getX() + "; "
                + maxLine.getEndPoint().getY() + "), длина = " + maxLine.getLength());
    }

    private static void clearOutputFile(String fileName) {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(fileName, false));
            out.print("");
        } catch (IOException e) {
            System.err.println("Ошибка очистки файла: " + e);
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }

    private static void writeResultsToFile(
            String fileName,
            int runCounter,
            Shape shape,
            double totalLength,
            Line minLine,
            Line maxLine) {
        PrintWriter out = null;
        try {
            out = new PrintWriter(new FileWriter(fileName, true));
            Point[] points = shape.getPoints();
            Line[] lines = shape.getLines();

            out.println("Результаты расчёта №" + runCounter + ":");
            out.println("Последовательность точек:");
            for (int i = 0; i < points.length; i++) {
                out.println("  Точка " + (i + 1) + ": (" + points[i].getX() + "; " + points[i].getY() + ")");
            }

            out.println("Линии между соседними точками:");
            for (int i = 0; i < lines.length; i++) {
                Point p1 = lines[i].getStartPoint();
                Point p2 = lines[i].getEndPoint();
                out.println("  Линия " + (i + 1) + ": (" + p1.getX() + "; " + p1.getY() + ") -> ("
                        + p2.getX() + "; " + p2.getY() + "), длина = " + lines[i].getLength());
            }

            out.println("Общая длина линии, соединяющей все точки: " + totalLength);
            out.println("Минимальный отрезок: (" + minLine.getStartPoint().getX() + "; "
                    + minLine.getStartPoint().getY() + ") -> (" + minLine.getEndPoint().getX() + "; "
                    + minLine.getEndPoint().getY() + "), длина = " + minLine.getLength());
            out.println("Максимальный отрезок: (" + maxLine.getStartPoint().getX() + "; "
                    + maxLine.getStartPoint().getY() + ") -> (" + maxLine.getEndPoint().getX() + "; "
                    + maxLine.getEndPoint().getY() + "), длина = " + maxLine.getLength());
            out.println();

            System.out.println("Результаты записаны в файл " + fileName);
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл: " + e);
        } finally {
            if (out != null) {
                out.close();
            }
        }
    }
}
