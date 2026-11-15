package semester1.practice10.homework;

import java.util.Locale;

public class Task1PolymorphicShapesAndTransforms {

    public static void main(String[] args) {
        System.out.println("================ ПОЛІМОРФНА ГЕОМЕТРІЯ ТА ІНТЕРФЕЙСИ ТРАНСФОРМАЦІЙ ================");

        AbstractShape2D[] shapes = {
                new CircleShape("Коло-Лінза", 0.0, 0.0, 5.0),
                new RectangleShape("Рамка-А", 2.0, 3.0, 4.0, 6.0),
                new ImmutableReferenceSquare("Еталон-Квадрат", 10.0, 10.0, 5.0)
        };

        System.out.println("[СТАН СЦЕНИ ДО ТРАНСФОРМАЦІЇ]:");
        printScene(shapes);
        System.out.println("Сумарна площа сцени: " + format(calculateTotalArea(shapes)) + " кв.од.");
        System.out.println();

        System.out.println("-> Виконуємо пакетну трансформацію (scale x2.0, rotate +45.0°) через instanceof...");
        transformScene(shapes, 2.0, 45.0);
        System.out.println();

        System.out.println("[СТАН СЦЕНИ ПІСЛЯ ТРАНСФОРМАЦІЇ]:");
        printScene(shapes);
        System.out.println("Нова сумарна площа сцени: " + format(calculateTotalArea(shapes)) + " кв.од.");
        System.out.println("==================================================================================");
    }

    public static double calculateTotalArea(AbstractShape2D[] shapes) {
        double total = 0;
        for (AbstractShape2D shape : shapes) {
            total += shape.getArea();
        }
        return total;
    }

    public static void transformScene(AbstractShape2D[] shapes, double scaleFactor, double rotateDeg) {
        for (AbstractShape2D shape : shapes) {
            boolean transformed = false;
            if (shape instanceof Scalable2D s) {
                s.scale(scaleFactor);
                System.out.println("   [Scalable2D] '" + shape.getName() + "' масштабовано в " + scaleFactor
                        + " разів (новий розмір: " + shape.getSizeInfo() + ")");
                transformed = true;
            }
            if (shape instanceof Rotatable2D r) {
                r.rotate(rotateDeg);
                System.out.println("   [Rotatable2D] '" + shape.getName() + "' повернуто на +" + rotateDeg
                        + "° (поточний кут: " + r.getRotationAngle() + "°)");
                transformed = true;
            }
            if (!transformed) {
                System.out.println("   [Info] '" + shape.getName()
                        + "' (final class) пропущено — не підтримує трансформації.");
            }
        }
    }

    private static void printScene(AbstractShape2D[] shapes) {
        for (int i = 0; i < shapes.length; i++) {
            System.out.println("  " + (i + 1) + ". " + shapes[i]);
        }
    }

    private static String format(double value) {
        return String.format(Locale.US, "%.2f", value);
    }
}

interface Scalable2D {
    double MIN_SCALE_FACTOR = 0.1;

    void scale(double factor);
}

interface Rotatable2D {
    void rotate(double deltaDegrees);

    double getRotationAngle();
}

abstract class AbstractShape2D {
    private final String name;
    private double centerX;
    private double centerY;

    public AbstractShape2D(String name, double centerX, double centerY) {
        this.name = name;
        this.centerX = centerX;
        this.centerY = centerY;
    }

    public String getName() {
        return name;
    }

    public abstract double getArea();

    public abstract double getPerimeter();

    // Розмір у вигляді тексту (перевизначається у нащадках)
    public String getSizeInfo() {
        return "";
    }

    // Додаткова інформація про фігуру для toString (перевизначається у нащадках)
    protected String describeExtra() {
        return getSizeInfo();
    }

    public final double getIsoperimetricQuotient() {
        double perimeter = getPerimeter();
        return 4 * Math.PI * getArea() / (perimeter * perimeter);
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%s['%s', center=(%.1f; %.1f), %s | S=%.2f, P=%.2f, Q=%.4f]",
                getClass().getSimpleName(), name, centerX, centerY, describeExtra(),
                getArea(), getPerimeter(), getIsoperimetricQuotient());
    }
}

class CircleShape extends AbstractShape2D implements Scalable2D {
    private double radius;

    public CircleShape(String name, double centerX, double centerY, double radius) {
        super(name, centerX, centerY);
        this.radius = (radius > 0) ? radius : 1.0;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void scale(double factor) {
        radius *= Math.max(Scalable2D.MIN_SCALE_FACTOR, factor);
    }

    @Override
    public String getSizeInfo() {
        return String.format(Locale.US, "r=%.2f", radius);
    }
}

class RectangleShape extends AbstractShape2D implements Scalable2D, Rotatable2D {
    private double width;
    private double height;
    private double rotationAngle;

    public RectangleShape(String name, double centerX, double centerY, double width, double height) {
        super(name, centerX, centerY);
        this.width = (width > 0) ? width : 1.0;
        this.height = (height > 0) ? height : 1.0;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void scale(double factor) {
        double safeFactor = Math.max(Scalable2D.MIN_SCALE_FACTOR, factor);
        width *= safeFactor;
        height *= safeFactor;
    }

    @Override
    public void rotate(double deltaDegrees) {
        rotationAngle = ((rotationAngle + deltaDegrees) % 360 + 360) % 360;
    }

    @Override
    public double getRotationAngle() {
        return rotationAngle;
    }

    @Override
    public String getSizeInfo() {
        return String.format(Locale.US, "%.2fx%.2f", width, height);
    }

    @Override
    protected String describeExtra() {
        return String.format(Locale.US, "%s, angle=%.1f°", getSizeInfo(), rotationAngle);
    }
}

final class ImmutableReferenceSquare extends AbstractShape2D {
    private final double side;

    public ImmutableReferenceSquare(String name, double centerX, double centerY, double side) {
        super(name, centerX, centerY);
        this.side = (side > 0) ? side : 1.0;
    }

    @Override
    public double getArea() {
        return side * side;
    }

    @Override
    public double getPerimeter() {
        return 4 * side;
    }

    @Override
    public String getSizeInfo() {
        return String.format(Locale.US, "side=%.2f", side);
    }
}