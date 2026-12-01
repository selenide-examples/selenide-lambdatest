package org.selenide.lt;

import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.CollectionCondition.sizeLessThan;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class SimpleTest {
  @Test
  void search() {
    open("https://selenide.org");
    $(".footer").find(byText("Who uses Selenide")).click();

    $$("#user-tags [data-tag]").shouldHave(sizeGreaterThan(8));
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(100));

    $("#user-tags [data-tag=ukraine]").click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(10), sizeLessThan(80));

    $("#user-tags [data-tag=healthcare]").click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeLessThan(20));

    $("#user-tags [data-tag=all]").click();
    $$("#selenide-users .user-card:not([hidden])").shouldHave(sizeGreaterThan(100));
  }
}
