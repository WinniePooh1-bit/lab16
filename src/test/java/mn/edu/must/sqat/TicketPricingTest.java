package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * EP болон BVA-д тулгуурласан тестүүд.
 *
 * <p>Хүлээгдэх үр дүнг TicketPricing-ийн Javadoc спецификациас авсан.</p>
 */
class TicketPricingTest {

    private final TicketPricing pricing = new TicketPricing();

    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "5, 0",
        "6, 5000",
        "17, 5000",
        "18, 10000",
        "64, 10000",
        "65, 4000",
        "120, 4000"
    })
    @DisplayName("Суурь үнэ насны анги болон зааг бүрд зөв байна")
    void basePriceMatchesAgeBoundaries(int age, int expectedPrice) {
        assertEquals(expectedPrice, pricing.basePrice(age));
    }

    @ParameterizedTest
    @CsvSource({"-1", "121"})
    @DisplayName("Нас зөвшөөрөгдсөн мужийн гадна бол exception үүсгэнэ")
    void basePriceRejectsInvalidAge(int age) {
        assertThrows(IllegalArgumentException.class, () -> pricing.basePrice(age));
    }

    @Test
    @DisplayName("Амралтын өдрийн 20 хувийн нэмэгдэл яг тооцогдоно")
    void weekendAddsTwentyPercent() {
        assertEquals(12000, pricing.finalPrice(30, true, 1));
    }

    @Test
    @DisplayName("Ажлын өдөр нэмэгдэл тооцохгүй")
    void weekdayHasNoSurcharge() {
        assertEquals(10000, pricing.finalPrice(30, false, 1));
    }

    @ParameterizedTest
    @CsvSource({
        "9, 10000",
        "10, 8500",
        "11, 8500"
    })
    @DisplayName("Бүлгийн хөнгөлөлт 10 хүнээс эхэлнэ")
    void groupDiscountStartsAtTen(int groupSize, int expectedPrice) {
        assertEquals(expectedPrice, pricing.finalPrice(30, false, groupSize));
    }

    @Test
    @DisplayName("Амралтын өдрийн нэмэгдлийн дараа бүлгийн хөнгөлөлт тооцно")
    void weekendAndGroupDiscountAreAppliedInOrder() {
        assertEquals(10200, pricing.finalPrice(30, true, 10));
    }

    @Test
    @DisplayName("Үнэгүй тасалбар дээр хувь тооцсон ч үнэ тэг хэвээр")
    void freeTicketRemainsFree() {
        assertEquals(0, pricing.finalPrice(4, true, 10));
    }

    @ParameterizedTest
    @CsvSource({"0", "-1"})
    @DisplayName("Бүлгийн хэмжээ нэгээс бага бол exception үүсгэнэ")
    void rejectsInvalidGroupSize(int groupSize) {
        assertThrows(
            IllegalArgumentException.class,
            () -> pricing.finalPrice(30, false, groupSize)
        );
    }
}
