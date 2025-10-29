package Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;
import static java.lang.Thread.sleep;
import static org.junit.jupiter.api.Assertions.assertTrue;
import com.codeborne.selenide.WebElementCondition;
import org.junit.jupiter.api.Test;

public class VkvideoTest extends BaseTest {

    @Test
    public void testAppLaunch() throws InterruptedException {

        step01(); //Запуск
        step02(); //Закрыть первый экран
        step03(); //Закрыть предложение авторизации
        step04(); //Выбрать первое видео
        step05(); //Проверить воспроизведение

    }

    //Запуск
    public void step01(){
        try {
            super.setUp("com.vk.vkvideo", "com.vk.vkvideo.com.vk.video.features.links.VkVideoLinkRedirActivity");
        }catch (Exception ex){
            System.out.println("Ошибка при запуске:");
        }
    }

    // Закрываем первый экран (если есть)
    public void step02(){

        try {
            $x("//android.widget.ImageView[@resource-id=\"com.vk.vkvideo:id/close_btn_left\"]")
                    .shouldBe(visible, (WebElementCondition) 10000)
                    .click();
        } catch (Exception e) {
            System.out.println("Первый экран не найден");
        }
    }

    // Закрываем предложение авторизации (если есть)
    public void step03(){

        try {

            $x("//android.widget.Button[@resource-id=\"com.vk.vkvideo:id/fast_login_tertiary_btn\"]")
                    .shouldBe(visible, (WebElementCondition) 5000)
                    .click();
        } catch (Exception e) {
            System.out.println("Предложение авторизации не найдено");
        }
    }
    // Выбираем первое видео в ленте
    public void step04(){

        $x("(//android.widget.ImageView[@resource-id=\"com.vk.vkvideo:id/preview\"])[1]")
                .shouldBe(visible, (WebElementCondition) 10000)
                .click();
    }

    // Проверка воспроизведения видео
    public void step05() throws InterruptedException {

        $x("//*[contains(@resource-id, 'video_player')]").shouldBe(visible, (WebElementCondition) 15000);


        $x("//*[contains(@resource-id, 'play')]").click();
        sleep(5000);


        boolean isPlaying = $x("//*[contains(@resource-id, 'progress')]").is(visible);
        assertTrue(isPlaying, "Видео должно воспроизводиться");
        System.out.println(isPlaying ? "Видео воспроизводится" : "Видео не воспроизводится");
    }


}

