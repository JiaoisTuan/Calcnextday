public class NextDayCalculator {

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0)
                || (year % 400 == 0);
    }

    public static int getDaysInMonth(int month, int year) {
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                return 31;

            case 4: case 6: case 9: case 11:
                return 30;

            case 2:
                return isLeapYear(year) ? 29 : 28;

            default:
                throw new IllegalArgumentException("Invalid month: " + month);
        }
    }

    public static String nextDay(int day, int month, int year) {
        validateDate(day, month, year);

        int daysInMonth = getDaysInMonth(month, year);

        if (isEndOfMonth(day, daysInMonth)) {
            day = 1;
            month = nextMonth(month);

            if (month == 1) {
                year++;
            }
        } else {
            day++;
        }

        return formatDate(day, month, year);
    }


    private static boolean isEndOfMonth(int day, int daysInMonth) {
        return day == daysInMonth;
    }

    private static int nextMonth(int month) {
        return (month == 12) ? 1 : month + 1;
    }

    private static String formatDate(int day, int month, int year) {
        return day + "/" + month + "/" + year;
    }

    private static void validateDate(int day, int month, int year) {
        int maxDay = getDaysInMonth(month, year);

        if (day <= 0 || day > maxDay) {
            throw new IllegalArgumentException("Invalid day: " + day);
        }
    }
}