public class Praktikum {

    public static void main(String[] args) {
        // Передаём имя для проверки
        String testName = "Тимоти Шаламе";

        // Создаём экземпляр класса Account
        Account account = new Account(testName);

        // Вызываем метод проверки и сохраняем результат
        boolean isValid = account.checkNameToEmboss();

        // Выводим результат в консоль
        System.out.println("Можно ли напечатать имя «" + testName + "» на карте? " + isValid);
    }
}