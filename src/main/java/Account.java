public class Account {

    private final String name;

    public Account(String name) {
        this.name = name;
    }

    public boolean checkNameToEmboss() {
        /*
          1. Проверяем, что строка не null,
             и проверяем длину (от 3 до 19 символов включительно).
        */
        if (name == null || name.length() < 3 || name.length() > 19) {
            return false;
        }

        /*
          2. Проверяем, что пробел не стоит в самом начале или самом конце.
        */
        if (name.startsWith(" ") || name.endsWith(" ")) {
            return false;
        }

        /*
          3. Проверяем, что в строке ровно один пробел:
             - indexOf(" ") находит первый пробел
             - lastIndexOf(" ") находит последний пробел
             Если они равны и не равны -1, значит пробел ровно один.
        */
        int firstSpace = name.indexOf(" ");
        int lastSpace = name.lastIndexOf(" ");

        return firstSpace != -1 && firstSpace == lastSpace;
    }
}
