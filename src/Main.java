import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void checkYear (int year){
        if ( year > 1584 && year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println( year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
    }
    public static void checkDevice (int clientDeviceYear,int clientOS){

        if (clientOS == 1 && clientDeviceYear >= LocalDate.now().getYear()) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else {
            System.out.println("Установите облегченную версию приложения для " + (clientOS == 1 ? "Android" : "iOS") + " по ссылке");
        }
    }
    public static int checkDeliveryDistance (int distanceDelivery){
        if (distanceDelivery <= 20) {
            return 1;
        } else if (distanceDelivery <= 60) {
            return 2;
        } else if (distanceDelivery <= 100) {
            return 3;
        } else {
            System.out.println("Доставка невозможна!");
            return -1;
        }
    }
    public static void main(String[] args) {
        System.out.println("Задача 1:");
        int year = 2021;
        checkYear(year);
        System.out.println();
        System.out.println("Задача 2:");
        int clientOS = 0;
        int clientDeviceYear = 2025;
        checkDevice (clientDeviceYear,clientOS);
        System.out.println();
        System.out.println("Задача 3:");
        int deliveryDistance = 95;
        int deliveryDays = checkDeliveryDistance(deliveryDistance);
        if (deliveryDays != -1) {
            System.out.println("Потребуется дней:  " + deliveryDays);
        }
    }
}