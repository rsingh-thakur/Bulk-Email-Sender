package com.example.mailsender.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelService {

    public List<String> extractEmails(MultipartFile file) throws Exception {
        List<String> emails = new ArrayList<>();
        
        try (InputStream is = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(is)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);
            
            int emailColumnIndex = -1;
            
            // Find the "email" column
            for (Cell cell : headerRow) {
                if (cell.getStringCellValue().equalsIgnoreCase("email")) {
                    emailColumnIndex = cell.getColumnIndex();
                    break;
                }
            }
            
            if (emailColumnIndex == -1) {
                throw new RuntimeException("Could not find a column named 'email' in the Excel file.");
            }
            
            // Read all rows (skip header)
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    Cell cell = row.getCell(emailColumnIndex);
                    if (cell != null && cell.getCellType() == CellType.STRING) {
                        String email = cell.getStringCellValue().trim();
                        if (!email.isEmpty() && email.contains("@")) {
                            emails.add(email);
                        }
                    }
                }
            }
        }
        
        return emails;
    }
}
