package home.paulus;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.itemWithText;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

@Epic("Web UI Tests")
@Feature("Search Functionality")
@Owner("Paulus")
public class SearchTest extends BaseTest {
    private final ElementsCollection mainMenuLinks = $$(".main-menu-pages > a");


    @Test
    @DisplayName("Search for Selenide on selenide.org and verify 'Quick start' link")
    @Description("This test opens the selenide.org website, checks the main menu links, and ensures the 'Quick start' link is present.")
    @Severity(SeverityLevel.CRITICAL)
    @Link(name = "Selenide Website", url = "https://selenide.org/")
    @Issue("WEB-123")
    @TmsLink("TMS-456")
    public void searchForSelenide() {
        // Act
        open("https://selenide.org/");
        mainMenuLinksShouldBeAvailable();
        oneMenuLinkShouldContainQuickStart();
    }

    @Step("Main menu links count should be greater than 5")
    public void mainMenuLinksShouldBeAvailable() {
        mainMenuLinks.shouldHave(sizeGreaterThan(5));
    }

    @Step("One menu link should contain 'Quick start'")
    public void oneMenuLinkShouldContainQuickStart() {
        mainMenuLinks.shouldHave(itemWithText("Quick start"));
    }
}
