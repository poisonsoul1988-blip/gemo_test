package tests;

import org.junit.jupiter.api.DisplayName;
import pages.MainPage;
import org.junit.jupiter.api.Test;
import testdata.TestDataMainPageCatalog;

import static io.qameta.allure.Allure.step;
import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;


public class MainPageCatalogTest extends MainPageTestBase {

    MainPage mainPage = new MainPage();

    @Test
    @DisplayName("Successful catalog opening")
    void openCatalogTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });

        step("Open catalog", () -> {
            mainPage
                    .openCatalog();
        });

        step("Check that catalog is opened", () -> {
            mainPage
                .checkMedicalServicesTabVisible();
            mainPage
                .checkStudiesTabVisible();
        });
    }

    @Test
    @DisplayName("Successful catalog closing")
    void closeCatalogTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });

        step("Open catalog", () -> {
            mainPage
                    .openCatalog();
            mainPage
                    .checkMedicalServicesTabVisible();
            mainPage
                    .checkStudiesTabVisible();
        });

        step("Close catalog", () -> {
            mainPage
                    .closeCatalog();
        });

        step("Check that catalog is closed", () -> {
            mainPage
                .checkMedicalServicesTabInvisible();
            mainPage
                .checkStudiesTabInvisible();
        });
    }

    @Test
    @DisplayName("Default Active Tab")
    void studiesTabDefaultStateTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });

        step("Open catalog", () -> {
            mainPage
                    .openCatalog();
        });

        step("Check that Studies Tab is active", () -> {
            mainPage
                    .checkStudiesTabIsActive();
        });

    }

    @Test
    @DisplayName("Successful catalog tab switching")
    void catalogTabSwitchingTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });


        step("Open catalog", () -> {
            mainPage
                    .openCatalog();
        });

        step("Switch to Medical Services Tab", () -> {
        mainPage.openMedicalServicesTab();
        });

        step("Check that Medical Services Tab is active", () -> {
        mainPage.checkMedicalServicesTabIsActive();
        });

        step("Switch to Study Tab", () -> {
        mainPage.openStudiesTab();
        });

        step("Check that Study Tab is active", () -> {
        mainPage.checkStudiesTabIsActive();
        });
    }

    @Test
    @DisplayName("Available sections of Studies Tab")
    void studiesTabCategoryTitlesTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });

        step("Open catalog", () -> {
            mainPage
                    .openCatalog();
        });

        step("Check available titles", () -> {
        mainPage.checkStudiesTabIsActive();

        List<String> actualTitles = mainPage.getActualCategoryTitles();

        assertThat(actualTitles)
                .isEqualTo(TestDataMainPageCatalog
                        .expectedStudiesTabCategoryTitles());

        });
    }

    @Test
    @DisplayName("Available sections of Medical Services Tab")
    void medicalServicesTabCategoryTitlesTest(){

        step("Open main page", () -> {
            mainPage
                    .openPage();
        });

        step("Open catalog and switch to Medical Services tab", () -> {
            mainPage
                    .openCatalog();
            mainPage
                    .openMedicalServicesTab();
        });

        step("Check available titles", () -> {
        mainPage.checkMedicalServicesTabIsActive();

        List<String> actualTitles = mainPage.getActualCategoryTitles();

        assertThat(actualTitles)
                .isEqualTo(TestDataMainPageCatalog
                        .expectedMedicalServicesTabCategoryTitles());
        });
    }



}
