package com.utils.MedSync.pillpilot.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.utils.MedSync.pillpilot.model.PillCalendar;
import com.utils.MedSync.pillpilot.utils.DateUtils;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class PdfGeneratorService {

    private final DateUtils dateUtils;

    PdfGeneratorService(DateUtils dateUtils) {
        this.dateUtils = dateUtils;
    }

    public byte[] generateTablePdf() {
        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Título del documento
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Reporte de Productos", fontTitle);
            title.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            // Crear Tabla (3 columnas)
            PdfPTable table = new PdfPTable(3);
            table.setWidthPercentage(100f); // Ancho total de la página
            table.setSpacingBefore(10f);

            // Estilo para el encabezado
            Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

            // Definir Encabezados
            writeHeader(table, "ID", fontHeader);
            writeHeader(table, "Producto", fontHeader);
            writeHeader(table, "Stock", fontHeader);

            // Añadir datos de ejemplo
            table.addCell("001");
            table.addCell("Laptop Gaming");
            table.addCell("15");

            table.addCell("002");
            table.addCell("Mouse Inalámbrico");
            table.addCell("50");

            document.add(table);
            document.close();

        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }

    private void writeHeader(PdfPTable table, String title, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(title, font));
        cell.setBackgroundColor(java.awt.Color.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5);
        table.addCell(cell);
    }

    private void addCenteredCell(PdfPTable table, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text));
        cell.setHorizontalAlignment(Element.ALIGN_CENTER); // Alineación horizontal
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);   // Alineación vertical
        cell.setPadding(5); // Un poco de aire para que no pegue a los bordes
        table.addCell(cell);
    }

    public byte[] createPdfByParameters(List<PillCalendar> calendar) {

        Document document = new Document(PageSize.A4);
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try{

            PdfWriter.getInstance(document, out);
            document.open();

            // Título del documento
            Font fontTitle = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Calendario de medicación", fontTitle);
            title.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(title);
            document.add(Chunk.NEWLINE);

            // Crear Tabla (4 columnas)
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100f); // Ancho total de la página
            table.setSpacingBefore(10f);

            // Estilo para el encabezado
            Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD);

            // Definir Encabezados
            writeHeader(table, "Toma", fontHeader);
            writeHeader(table, "Día", fontHeader);
            writeHeader(table, "Fecha", fontHeader);
            writeHeader(table, "Hora", fontHeader);

            // Añadir datos de ejemplo
            for (PillCalendar pillCalendar : calendar) {
                addCenteredCell(table, String.valueOf(pillCalendar.intakeNumber()));
                addCenteredCell(table, String.valueOf(pillCalendar.dayOfWeek()));
                addCenteredCell(table, pillCalendar.date().toString());
                addCenteredCell(table, dateUtils.formatHour(pillCalendar.time()));
            }

            document.add(table);
            document.close();

        }catch(DocumentException e){
            e.printStackTrace();
        }

        return out.toByteArray();

    }
}