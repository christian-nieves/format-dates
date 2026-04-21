package com.pluralsight;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class FormatDates {
    public static void main(String[] args) {

        LocalDate todayDate = LocalDate.now();
        LocalDateTime todayDateTime = LocalDateTime.now();

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedDate = todayDate.format(dateTimeFormatter);

        System.out.println(formattedDate);

        System.out.println(todayDate);

        DateTimeFormatter dateTimeFormatter1 = DateTimeFormatter.ofPattern("EEEE dd, yyyy");
        String formattedDate1 = todayDate.format(dateTimeFormatter1);
        System.out.println(formattedDate1);

        DateTimeFormatter dateTimeFormatter2 = DateTimeFormatter.ofPattern("EEEE, MMM dd HH:mm");
        String formattedDateTime = todayDateTime.format(dateTimeFormatter2);
        System.out.println(formattedDateTime);

        DateTimeFormatter dateTimeFormatter3 = DateTimeFormatter.ofPattern("h:mm a 'on' dd-MMM-yyyy 'in local time zone'");
        String formarttedDateTimeOn = todayDateTime.format(dateTimeFormatter3);
        System.out.println(formarttedDateTimeOn);





    }
}
