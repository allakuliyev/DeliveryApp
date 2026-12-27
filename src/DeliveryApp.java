import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        Parcel parcel;
        String typeOfParcel;

        while (true) {
            System.out.println("Напишите тип посылки (Стандартная, Хрупкая, Скоропортящаяся): ");
            typeOfParcel = scanner.nextLine();

            if (typeOfParcel.equals("Стандартная")
                    || typeOfParcel.equals("Хрупкая")
                    || typeOfParcel.equals("Скоропортящаяся")) {
                break;
            } else {
                System.out.println("Выбранный тип посылки не принимается! Выберите из доступных типов!");
            }
        }

        System.out.println("Вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("День отправления:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        int timeToLive = 0;
        if (typeOfParcel.equals("Скоропортящаяся")) {
            System.out.println("Срок годности в днях:");
            timeToLive = Integer.parseInt(scanner.nextLine());
        }

        switch (typeOfParcel) {
            case "Стандартная":
                parcel = new StandardParcel(weight, description, deliveryAddress, sendDay);
                break;
            case "Хрупкая":
                parcel = new FragileParcel(weight, description, deliveryAddress, sendDay);
                break;
            case "Скоропортящаяся":
                parcel = new PerishableParcel(weight, description, deliveryAddress, sendDay, timeToLive);
                break;
            default:
                return;
        }

        allParcels.add(parcel);
        System.out.println("Посылка добавлена");

    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.delivery();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.deliveryCost;
        }
        System.out.println("Общая стоимость всех доставок: " + totalCost);
    }

}
