package org.selenide.lt;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.CollectionCondition.sizeLessThan;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;

public class AnnotatedPageObjectTest {
  @BeforeEach
  void setUp() {
    open("https://selenide.org/users.html");
  }

  @Test
  void showsAllKnownSelenideUsers() {
    SelenideUsersPage page = page();
    page.users.shouldHave(sizeGreaterThan(100));

    page.filterByTag("australia");
    page.users.shouldHave(sizeLessThan(10));

    page.showAll.click();
    page.users.shouldHave(sizeGreaterThan(100));
  }

  @Test
  void canFilterByTag() {
    SelenideUsersPage page = page();
    page.filterByTag("usa");
    page.users.shouldHave(sizeGreaterThan(40), sizeLessThan(80));
  }

  private static class SelenideUsersPage {
    @FindBy(css = "#selenide-users .user-card:not([hidden])")
    ElementsCollection users;

    @FindBy(css = "#user-tags [data-tag=all]")
    SelenideElement showAll;

    @FindBy(css = "#user-tags [data-tag]")
    ElementsCollection userTags;

    public void filterByTag(String tag) {
      userTags.stream()
        .filter(el -> tag.equals(el.attr("data-tag")))
        .findAny().orElseThrow(() -> new AssertionError("User tag not found: " + tag))
        .click();
    }
  }
}
