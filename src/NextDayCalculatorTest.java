import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

public class NextDayCalculatorTest {

    @Test
    @DisplayName("Ngày bình thường")
    void testNormalDay() {
        assertEquals("2/1/2018",
                NextDayCalculator.nextDay(1, 1, 2018));
    }

    @Test
    @DisplayName("Cuối tháng 31 ngày")
    void testEndOfMonth31() {
        assertEquals("1/2/2018",
                NextDayCalculator.nextDay(31, 1, 2018));
    }

    @Test
    @DisplayName("Cuối tháng 30 ngày")
    void testEndOfMonth30() {
        assertEquals("1/5/2018",
                NextDayCalculator.nextDay(30, 4, 2018));
    }

    @Test
    @DisplayName("Tháng 2 năm thường")
    void testFebruaryNonLeapYear() {
        assertEquals("1/3/2018",
                NextDayCalculator.nextDay(28, 2, 2018));
    }

    @Test
    @DisplayName("Tháng 2 năm nhuận")
    void testFebruaryLeapYear() {
        assertEquals("1/3/2020",
                NextDayCalculator.nextDay(29, 2, 2020));
    }

    @Test
    @DisplayName("Cuối năm")
    void testEndOfYear() {
        assertEquals("1/1/2019",
                NextDayCalculator.nextDay(31, 12, 2018));
    }

    @Test
    @DisplayName("Month không hợp lệ")
    void testInvalidMonth() {
        assertThrows(IllegalArgumentException.class, () ->
                NextDayCalculator.nextDay(10, 13, 2020));
    }

    @Test
    @DisplayName("Day không hợp lệ")
    void testInvalidDay() {
        assertThrows(IllegalArgumentException.class, () ->
                NextDayCalculator.nextDay(31, 4, 2020));
    }
}