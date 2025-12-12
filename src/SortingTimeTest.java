public class SortingTimeTest {
    public static void main(String[] args) {
        // Создаем секундомер
        StopWatch stopWatch = new StopWatch();

        // Создаем массив из 100000 случайных чисел
        int[] numbers = generateRandomArray(100000);

        // Запускаем секундомер
        stopWatch.start();

        // Сортируем массив методом выбора
        selectionSort(numbers);

        // Останавливаем секундомер
        stopWatch.stop();

        // Выводим результаты
        System.out.println("Время выполнения сортировки 100000 чисел: " +
                stopWatch.getElapsedTime() + " миллисекунд");

        // Проверяем первые и последние элементы для демонстрации
        System.out.println("Первые 10 элементов после сортировки:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println("\n...");
        System.out.println("Последние 10 элементов после сортировки:");
        for (int i = numbers.length - 10; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }

    // Генерация массива случайных чисел
    public static int[] generateRandomArray(int size) {
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = (int)(Math.random() * 1000000);
        }
        return array;
    }

    // Сортировка методом выбора
    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            // Находим минимальный элемент в неотсортированной части
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Меняем найденный минимальный элемент с первым элементом
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}