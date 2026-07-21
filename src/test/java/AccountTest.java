import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class AccountTest {

    private final String name;
    private final boolean expectedResult;

    public AccountTest(String name, boolean expectedResult) {
        this.name = name;
        this.expectedResult = expectedResult;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0} | Ожидаемый результат: {1}")
    public static Object[][] getTestData() {
        return new Object[][] {
                {"Тимоти Шаламе", true}, // Идеальное имя
                {"Ти", false}, // Меньше 3 символов
                {"ТимотиШаламеСлишком", false}, // Больше 19 символов (20)
                {"ТимотейШевроле", false}, // Нет пробелов
                {"Тимоти  Шаламе", false}, // Больше одного пробела
                {" Тимоти", false}, // Пробел в начале
                {"Шаламе ", false}, // Пробел в конце
                {"Т Ш", true}, // Минимально допустимая длина (3 символа)
                {"Тимоти Шаламеевичхх", true} // Максимально допустимая длина (19 символов)
        };
    }

    @Test
    @DisplayName("Проверка валидации имени для эмбоссирования")
    @Description("Метод проверяет различные вариации имени на соответствие требованиям")
    public void testCheckNameToEmboss() {
        Account account = new Account(name);
        boolean actualResult = account.checkNameToEmboss();
        assertEquals("Ошибка валидации для строки: '" + name + "'", expectedResult, actualResult);
    }
}