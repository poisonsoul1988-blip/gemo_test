package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import java.util.List;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MainPage {

    private SelenideElement catalogButton = $(".catalog-popup-button.js-catalog-popup-open");
    private SelenideElement studiesTab = $("a[href='#research']");
    private SelenideElement medicalServicesTab = $("a[href='#services']");
    private SelenideElement studiesTabCatalog = $("#research");
    private SelenideElement medicalServicesTabCatalog = $("#services");

    //Actions
    @Step("Open main page")
    public void openPage() {
        open("");
    }
    @Step("Open catalog")
    public void openCatalog() {
        catalogButton.click();
    }

    @Step("Close catalog")
    public void closeCatalog() {
        catalogButton.shouldBe(visible, enabled).click();
        $(".catalog-popup__wrapper").shouldNotBe(visible);
    }

    @Step("Open Medical Services Tab")
    public void openMedicalServicesTab() {
        medicalServicesTab.click();
    }

    @Step("Open Studies Tab")
    public void openStudiesTab() {
        studiesTab.click();
    }

    @Step("Check that Studies Tab is visible")
    public void checkStudiesTabVisible() {
        studiesTab.shouldBe(visible);
    }

    @Step("Check that Studies Tab is active")
    public void checkStudiesTabIsActive() {
        studiesTabCatalog.shouldBe(visible);
    }

    @Step("Check that Medical Services Tab is active")
    public void checkMedicalServicesTabIsActive() {
        medicalServicesTabCatalog.shouldBe(visible);
    }

    @Step("Check that Medical Services Tab is visible")
    public void checkMedicalServicesTabVisible() {
        medicalServicesTab.shouldBe(visible);
    }

    @Step("Check that Studies Tab Tab is invisible")
    public void checkStudiesTabInvisible() {
        studiesTab.shouldNotBe(visible);
    }

    @Step("Check that Medical Services Tab is invisible")
    public void checkMedicalServicesTabInvisible() {
        medicalServicesTab.shouldNotBe(visible);
    }

    @Step("Get actual category titles")
    public List<String> getActualCategoryTitles() {
        return $$(".catalog-category__subtitle")
                .filter(visible)
                .texts();
    }
}
