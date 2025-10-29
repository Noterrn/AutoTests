package Test;

import com.codeborne.selenide.WebElementCondition;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.sleep;

public class ItalyVpnTest extends BaseTest {

    @Test
    public void testVpnConnection() {
        step01(); // Запуск приложения
        step02(); // Закрыть приветственный экран
        step03(); // Принять разрешения
        step04(); // Нажать кнопку подключения
        step05(); // Проверить статус подключения

    }

    // Запуск приложения
    public void step01() {
        try {
            super.setUp("com.helalik.italy.vpn", "com.helalik.italy.vpn/com.utils.SplashActivity");
        } catch (Exception ex) {
            System.out.println("Ошибка при запуске:");
        }
    }

    // Закрыть приветственный экран (если есть)
    public void step02() {
        try {
            $x("//*[contains(@text, 'Get Started') or contains(@text, 'Start') or contains(@text, 'Начать')]")
                    .shouldBe(visible, (WebElementCondition) 8000)
                    .click();
            System.out.println("Приветственный экран закрыт");
        } catch (Exception e) {
            System.out.println("Приветственный экран не найден или уже закрыт");
        }

        try {
            $x("//*[contains(@text, 'Skip') or contains(@text, 'Пропустить')]")
                    .shouldBe(visible, (WebElementCondition) 5000)
                    .click();
            System.out.println("Экран пропущен");
        } catch (Exception e) {
            System.out.println("Кнопка пропуска не найдена");
        }
    }


    // Принять разрешения и условия (если есть)
    public void step03() {
        try {

            $x("//*[contains(@text, 'Allow') or contains(@text, 'Разрешить') or contains(@text, 'OK')]")
                    .shouldBe(visible, (WebElementCondition) 5000)
                    .click();
            System.out.println("Разрешения приняты");
            sleep(2000);
        } catch (Exception e) {
            System.out.println("Окно разрешений не найдено");
        }


        try {
            $x("//*[contains(@text, 'Agree') or contains(@text, 'Согласен') or contains(@text, 'Accept')]")
                    .shouldBe(visible, (WebElementCondition) 5000)
                    .click();
            System.out.println("Условия приняты");
            sleep(2000);
        } catch (Exception e) {
            System.out.println("Окно условий не найдено");
        }

        try {
            $x("//android.widget.Button[contains(@resource-id, 'close') or contains(@resource-id, 'dismiss')]")
                    .shouldBe(visible, (WebElementCondition) 5000)
                    .click();
            System.out.println("Реклама закрыта");
        } catch (Exception e) {
            System.out.println("Реклама не найдена");
        }
    }

    // Нажать кнопку подключения VPN
    public void step04(){
        try {
            $x("//android.widget.ImageView[@resource-id=\"com.helalik.italy.vpn:id/lottie\"]")
                    .shouldBe(visible, (WebElementCondition) 10000)
                    .click();
        } catch (Exception e) {
            System.out.println("Не получилось нажать на кнопку");
        }
    }

    // Проверка статуса подключения
    public void step05() {
        String statusText = "Н";

        sleep(10000);

        try {
            statusText = $x("//*[contains(@resource-id, 'status')]").getText();
        } catch (Exception e1) {
            try {
                statusText = $x("//*[contains(@text, 'Connected') or contains(@text, 'Disconnected')]").getText();
            } catch (Exception e2) {
                statusText = "Статус не найден";
            }
        }

        System.out.println("Статус VPN подключения: " + statusText);
    }

}