package com.example.reports.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class ExportService {

    // Reports is folder mein save hongi (project ke andar "generated-reports")
    private static final String OUTPUT_DIR = "generated-reports";

    private File prepareFile(String fileName) {
        File dir = new File(OUTPUT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        return new File(dir, fileName);
    }

    // ---------- EXCEL ----------
    public File exportToExcel(String fileName, List<String> headers, List<List<String>> rows)
            throws IOException {

        File file = prepareFile(fileName + ".xlsx");

        try (Workbook workbook = new XSSFWorkbook();
             FileOutputStream out = new FileOutputStream(file)) {

            Sheet sheet = workbook.createSheet("Report");

            // Header row (bold)
            Row headerRow = sheet.createRow(0);
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            for (int i = 0; i < headers.size(); i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers.get(i));
                cell.setCellStyle(headerStyle);
            }

            // Data rows
            for (int r = 0; r < rows.size(); r++) {
                Row row = sheet.createRow(r + 1);
                List<String> data = rows.get(r);
                for (int c = 0; c < data.size(); c++) {
                    row.createCell(c).setCellValue(data.get(c));
                }
            }

            for (int i = 0; i < headers.size(); i++) {
                sheet.autoSizeColumn(i);
            }

            workbook.write(out);
        }
        return file;
    }

    // ---------- CSV ----------
    public File exportToCsv(String fileName, List<String> headers, List<List<String>> rows)
            throws IOException {

        File file = prepareFile(fileName + ".csv");

        try (PrintWriter writer = new PrintWriter(file, StandardCharsets.UTF_8)) {
            writer.println(String.join(",", headers.stream().map(this::escape).toList()));
            for (List<String> row : rows) {
                writer.println(String.join(",", row.stream().map(this::escape).toList()));
            }
        }
        return file;
    }

    // CSV mein comma ya quote ho to usse safe banata hai
    // ---------- PDF ----------
    public File exportToPdf(String fileName, String title, List<String> headers, List<List<String>> rows)
            throws IOException {

        File file = prepareFile(fileName + ".pdf");

        Document document = new Document();
        try (FileOutputStream out = new FileOutputStream(file)) {
            PdfWriter.getInstance(document, out);
            document.open();
            document.add(new Paragraph(title));
            document.add(new Paragraph(" "));

            PdfPTable table = new PdfPTable(headers.size());
            table.setWidthPercentage(100);
            for (String h : headers) {
                table.addCell(h);
            }
            for (List<String> row : rows) {
                for (String cell : row) {
                    table.addCell(cell == null ? "" : cell);
                }
            }
            document.add(table);
            document.close();
        } catch (Exception e) {
            throw new IOException("PDF generation failed: " + e.getMessage(), e);
        }
        return file;
    }
    private String escape(String value) {
        if (value == null) return "";
        String v = value.replace("\"", "\"\"");
        if (v.contains(",") || v.contains("\"") || v.contains("\n")) {
            return "\"" + v + "\"";
        }
        return v;
    }
}