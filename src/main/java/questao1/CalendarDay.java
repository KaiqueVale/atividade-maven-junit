package questao1;

import java.time.LocalDate;

public class CalendarDay {

    public String findDay(int day, int month, int year) {

        try {
            LocalDate data = LocalDate.of(year, month, day);

            int numeroDoDia = data.getDayOfWeek().getValue();

            switch (numeroDoDia) {
                case 1:
                    return "MONDAY";
                case 2:
                    return "TUESDAY";
                case 3:
                    return "WEDNESDAY";
                case 4:
                    return "THURSDAY";
                case 5:
                    return "FRIDAY";
                case 6:
                    return "SATURDAY";
                case 7:
                    return "SUNDAY";
                default:
                    return "ERRO";
            }

        } catch (Exception e) {

            throw new IllegalArgumentException("Data invalida! Verifique os numeros digitados.");
        }
    }
}