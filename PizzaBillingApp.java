package Billing_App;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.nio.file.Files;
import java.nio.file.Paths;

class ProfitCalculator {
    private static final String TRANSACTION_FILE = "transactions.xlsx";
    private static final String PROFIT_FILE = "monthly_profit.xlsx";

    // Method to calculate monthly revenue from transactions
    public static double calculateMonthlyRevenue() {
        double totalRevenue = 0.0;
        try (FileInputStream file = new FileInputStream(TRANSACTION_FILE);
             Workbook workbook = new XSSFWorkbook(file)) {
            
            Sheet sheet = workbook.getSheetAt(0);
            int rowCount = sheet.getLastRowNum();
            
            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                if (row != null) {
                    String dateStr = row.getCell(0).getStringCellValue();
                    LocalDate transactionDate = LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                    if (transactionDate.getMonth() == LocalDate.now().getMonth()) {
                        String totalStr = row.getCell(4).getStringCellValue().replace("₹", "");
                        totalRevenue += Double.parseDouble(totalStr);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading transactions file: " + e.getMessage());
        }
        return totalRevenue;
    }

    // Method to calculate and store monthly profit
    public static void calculateAndStoreMonthlyProfit(double rent, double labor, double electricity, double otherExpenses) {
        double revenue = calculateMonthlyRevenue();
        double totalExpenses = rent + labor + electricity + otherExpenses;
        double profit = revenue - totalExpenses;

        System.out.println("\n------ Monthly Profit Report ------");
        System.out.println("Total Revenue: ₹" + revenue);
        System.out.println("Total Expenses: ₹" + totalExpenses);
        System.out.println("Net Profit: ₹" + profit);
        System.out.println("-----------------------------------");

        storeProfitInExcel(LocalDate.now().getMonth().toString(), revenue, totalExpenses, profit);
    }

    // Method to store profit in an Excel file
    private static void storeProfitInExcel(String month, double revenue, double expenses, double profit) {
        try {
            Workbook workbook;
            Sheet sheet;
            File file = new File(PROFIT_FILE);

            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                workbook = new XSSFWorkbook(fis);
                sheet = workbook.getSheetAt(0);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
                sheet = workbook.createSheet("Profit Report");
                
                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("Month");
                header.createCell(1).setCellValue("Revenue");
                header.createCell(2).setCellValue("Expenses");
                header.createCell(3).setCellValue("Net Profit");
            }

            int rowCount = sheet.getLastRowNum();
            Row row = sheet.createRow(rowCount + 1);
            row.createCell(0).setCellValue(month);
            row.createCell(1).setCellValue("₹" + revenue);
            row.createCell(2).setCellValue("₹" + expenses);
            row.createCell(3).setCellValue("₹" + profit);

            FileOutputStream fos = new FileOutputStream(PROFIT_FILE);
            workbook.write(fos);
            fos.close();
            workbook.close();

            System.out.println("✅ Monthly profit stored in " + PROFIT_FILE);
        } catch (Exception e) {
            System.out.println("Error storing profit: " + e.getMessage());
        }
    }
}

// Main class to integrate the profit calculation
public class PizzaBillingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n------ Monthly Profit Calculation ------");
        System.out.print("Enter Monthly Rent: ₹");
        double rent = sc.nextDouble();
        System.out.print("Enter Monthly Labor Cost: ₹");
        double labor = sc.nextDouble();
        System.out.print("Enter Monthly Electricity Bill: ₹");
        double electricity = sc.nextDouble();
        System.out.print("Enter Other Expenses (Marketing, Maintenance, etc.): ₹");
        double otherExpenses = sc.nextDouble();

        ProfitCalculator.calculateAndStoreMonthlyProfit(rent, labor, electricity, otherExpenses);
        sc.close();
    }
}
