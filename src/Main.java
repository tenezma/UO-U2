//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //1
        char clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        //2
        clientOS = 0;
        int clientDeviceYear = 2015;
        boolean soft = clientDeviceYear <= 2015;
        if (clientOS == 0 && soft) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 1 && soft) {
            System.out.println("Установите облегченную версию приложения для android по ссылке");
        } else if (clientOS == 0 && !soft) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if ((clientOS == 1 && !soft)) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        //3
        int year = 1800;
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.printf(year + " год является високосным");
        } else {
            System.out.println(year + " не високосный год");
        }
        //4
        int deliveryDistany = 21;
        if (deliveryDistany <= 20) {
            System.out.println("доставка займет 1 сутки");
        } else if (deliveryDistany > 20 && deliveryDistany <= 60) {
            System.out.println("доставка займет 2е суток");
        } else if (deliveryDistany > 60 && deliveryDistany <= 100) {
            System.out.println("доставка займет 3е суток");
        } else {
            System.out.println("доставки нет");
        }
        //5
        byte monthNomber = 9;
        switch (monthNomber){
            case 1:
                System.out.println("зима");
                break;
            case 2:
                System.out.println("зима");
                break;
            case 3:
                System.out.println("весна");
                break;
            case 4:
                System.out.println("весна");
                break;
            case 5:
                System.out.println("весна");
                break;
            case 6:
                System.out.println("лето");
                break;
            case 7:
                System.out.println("лето");
                break;
            case 8:
                System.out.println("лето");
                break;
            case 9:
                System.out.println("осень");
                break;
            case 10:
                System.out.println("осень");
                break;
            case 11:
                System.out.println("осень");
                break;
            case 12:
                System.out.println("зима");
                break;
            default:
                System.out.println("такого месяца нет");
        }
    }
}
