public class CircleArrayTest {
    public static void main(String[] args) {
        // Создаем массив из 5 объектов Circle
        Circle[] circles = new Circle[5];

        // Инициализируем массив с разными радиусами
        circles[0] = new Circle(3.0);
        circles[1] = new Circle(5.0);
        circles[2] = new Circle(7.0);
        circles[3] = new Circle(2.0);
        circles[4] = new Circle(4.0);

        // Находим круг с максимальной площадью
        Circle maxCircle = circles[0];
        for (int i = 1; i < circles.length; i++) {
            if (circles[i].getArea() > maxCircle.getArea()) {
                maxCircle = circles[i];
            }
        }

        // Выводим результаты
        System.out.println("Все круги:");
        for (int i = 0; i < circles.length; i++) {
            System.out.printf("Круг %d: радиус=%.2f, площадь=%.2f\n",
                    i, circles[i].getRadius(), circles[i].getArea());
        }

        System.out.printf("\nКруг с максимальной площадью: радиус=%.2f, площадь=%.2f\n",
                maxCircle.getRadius(), maxCircle.getArea());
    }
}