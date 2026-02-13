package com.utils.MedSync.pillpilot.controller;

import com.utils.MedSync.pillpilot.model.PillCalendar;
import com.utils.MedSync.pillpilot.service.PdfGeneratorService;
import com.utils.MedSync.pillpilot.service.PillPilotService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
public class PillPilotController {

    private final PdfGeneratorService pdfService;
    private final PillPilotService  pillPilotService;

    public PillPilotController(PdfGeneratorService pdfService,  PillPilotService pillPilotService) {
        this.pdfService = pdfService;
        this.pillPilotService = pillPilotService;
    }

    @GetMapping("/test/download/pdf")
    public ResponseEntity<byte[]> downloadPdf() {
        byte[] pdfContent = pdfService.generateTablePdf();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        // "attachment" fuerza la descarga, "inline" lo abre en el navegador
        //headers.setContentDisposition(ContentDisposition.attachment().filename("reporte.pdf").build());

        return new ResponseEntity<>(pdfContent, headers, HttpStatus.OK);
    }

    /**
     * Generate a calendar pill PDF based on:
     * - number of days
     * - times per day
     * - starting date-time
     */
    @GetMapping("/generatePdf-v1")
    public ResponseEntity<byte[]> generatePdfByNumberOfDosesAndStartDay(
            @RequestParam int numberOfDays,
            @RequestParam int timesPerDay,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDateTime
    ) {
        // 1. Generar el calendario de tomas
        List<PillCalendar> calendar = pillPilotService.generateCalendar(numberOfDays, timesPerDay, startDateTime);

        // 2. Crear el PDF (implementación pendiente)
        byte[] pdfBytes = pdfService.createPdfByParameters(calendar);

        // 3. Preparar headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "pill-calendar.pdf");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

}
