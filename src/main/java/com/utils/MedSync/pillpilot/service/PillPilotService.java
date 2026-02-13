package com.utils.MedSync.pillpilot.service;

import com.utils.MedSync.pillpilot.model.PillCalendar;
import com.utils.MedSync.pillpilot.model.enums.DayOfWeek;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PillPilotService {

    public List<PillCalendar> generateCalendar(int numberOfDays, int timesPerDay, LocalDateTime startDateTime) {

        List<PillCalendar> calendar = new ArrayList<>();

        long intervalHours = 24 / timesPerDay;
        int counter = 1;

        for (int day = 0; day < numberOfDays; day++) {
            for (int t = 0; t < timesPerDay; t++) {

                LocalDateTime doseTime = startDateTime
                        .plusDays(day)
                        .plusHours(t * intervalHours);

                LocalDate date = doseTime.toLocalDate();

                DayOfWeek customDayOfWeek = mapToCustomDayOfWeek(doseTime.getDayOfWeek());

                calendar.add(new PillCalendar(
                        counter++,
                        customDayOfWeek,
                        date,
                        doseTime
                ));
            }
        }

        return calendar;
    }

    private DayOfWeek mapToCustomDayOfWeek(java.time.DayOfWeek javaDay) {
        return switch (javaDay) {
            case MONDAY -> DayOfWeek.LUNES;
            case TUESDAY -> DayOfWeek.MARTES;
            case WEDNESDAY -> DayOfWeek.MIERCOLES;
            case THURSDAY -> DayOfWeek.JUEVES;
            case FRIDAY -> DayOfWeek.VIERNES;
            case SATURDAY -> DayOfWeek.SABADO;
            case SUNDAY -> DayOfWeek.DOMINGO;
        };
    }

}
