import java.util.Scanner;
import ru.netology.service.CustomsService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int price, weight;
        System.out.print("Введите цену товара (руб.): ");
        price = scanner.nextInt();
        System.out.print("Введите вес товара (кг): ");
        weight = scanner.nextInt();
        scanner.close();  // IDE жалуется на утечку памяти, если не закрыть сканнер

        int tax = CustomsService.calculateCustoms(price, weight);
        System.out.println("Размер пошлины (руб.): " + tax);
    }
}
