package app;

import java.util.Scanner;

public class Payment {
    // Payment constants
    private static final float DOWNPAYMENT_PERCENTAGE = 0.20f;
    private static final String RECEIPT_HEADER = "════════════════════════════════════════════════════════════";
    private static final String RECEIPT_SEPARATOR = "------------------------------------------------------------";
    
    // Payment options
    private static final int CASH_PAYMENT = 1;
    private static final int INSTALLMENT_PAYMENT = 2;
    
    // Payment methods
    private static final int CASH = 1;
    private static final int GCASH = 2;
    private static final int BANK = 3;
    
    // Instance variables
    private static float total;
    private static float userPayment;
    private static String transactionNumber;
    private static String accountNumber;
    private static String customerName;
    private static float change;
    private static float balance;
    private static UserInfo currentUser; // Add reference to UserInfo
    
    private static final Scanner scanner = new Scanner(System.in);
    
    // Set current user
    public static void setCurrentUser(UserInfo user) {
        currentUser = user;
    }
    
    // Get total amount
    public static float getTotal(float amount) {
        total = amount;
        return total;
    }
    
    // Show payment options
    public static void printOption() {
        System.out.println("""
            1. Cash
            2. Installment
            """);
    }
    
    // Process payment option selection
    public static int paymentOption(int option) {
        switch(option) {
            case CASH_PAYMENT:
                System.out.println("""
                    1. Cash
                    2. Gcash
                    3. Bank
                    """);
                break;
            case INSTALLMENT_PAYMENT:
                System.out.println("""
                    1. 2 payments
                    2. 3 payments
                    3. 4 payments
                    """);
                break;
            default:
                System.out.println("Invalid payment option");
                break;
        }
        return option;
    }
    
    // Process payments
    public static int paymentProcess(int paymentType, int paymentMethod) {
        try {
            switch(paymentType) {
                case CASH_PAYMENT:
                    processCashPaymentType(paymentMethod);
                    break;
                case INSTALLMENT_PAYMENT:
                    processInstallmentPaymentType(paymentMethod);
                    break;
                default:
                    System.out.println("Invalid payment type");
                    break;
            }
        } catch (Exception e) {
        	e.printStackTrace();
            System.out.println("Error processing payment. Please try again.");
        }
        return paymentMethod;
    }
    
    // Process cash payment types
    private static void processCashPaymentType(int method) {
        switch(method) {
            case CASH:
                processCashPayment();
                break;
            case GCASH:
                processGcashPayment();
                break;
            case BANK:
                processBankPayment();
                break;
            default:
                System.out.println("Invalid payment method");
                break;
        }
    }
    
    // Process different payment methods
    private static void processCashPayment() {
        customerName = currentUser.getName(); // Get name from UserInfo
        System.out.print("Enter your amount of money: ");
        userPayment = getFloatInput();
        processTransaction();
    }
    
    private static void processGcashPayment() {
        customerName = currentUser.getName(); // Get name from UserInfo
        collectPaymentDetails("Gcash");
        processTransaction();
    }
    
    private static void processBankPayment() {
        customerName = currentUser.getName(); // Get name from UserInfo
        collectPaymentDetails("Bank");
        processTransaction();
    }
    
    // Helper method to collect payment details
    private static void collectPaymentDetails(String paymentType) {
        System.out.printf("Enter your %s transaction number: ", paymentType);
        transactionNumber = scanner.nextLine();
        System.out.printf("Enter your %s number: ", paymentType);
        accountNumber = scanner.nextLine();
        System.out.print("Enter your amount of money: ");
        userPayment = getFloatInput();
    }
    
    // Process transaction
    private static void processTransaction() {
        change = userPayment - total;
        balance = total - userPayment;
        
        if (userPayment >= total) {
            System.out.printf("Your change is: %.2f%n", change);
        } else {
            System.out.printf("Your remaining balance is: %.2f%n", balance);
        }
    }
    
    // Process installment payments
    private static void processInstallmentPaymentType(int months) {
        try {
            customerName = currentUser.getName(); // Get name from UserInfo
            float downPayment = total * DOWNPAYMENT_PERCENTAGE;
            float remainingBalance = total - downPayment;
            float monthlyPayment = remainingBalance / (months + 1);
            
            processDownPayment(downPayment);
            System.out.printf("Monthly payment amount: %.2f for %d months%n", monthlyPayment, months + 1);
        } catch (Exception e) {
            System.out.println("Error processing installment payment. Please try again.");
        }
    }
    
    private static void processDownPayment(float downPayment) {
        System.out.printf("""
            Downpayment amount: %.2f
            Please pay your downpayment: """, downPayment);
        
        userPayment = getFloatInput();
        float downPaymentChange = userPayment - downPayment;
        
        if (userPayment >= downPayment) {
            if (downPaymentChange == 0) {
                System.out.println("Downpayment successful");
            } else {
                System.out.printf("Your change is: %.2f%nDownpayment successful%n", downPaymentChange);
            }
        } else {
            System.out.println("Payment must be equal to or greater than the downpayment amount");
        }
    }
    
    // Print receipts
    public static void paymentCashSummary() {
        printReceipt("Cash", null, null);
    }
    
    public static void paymentGcashSummary() {
        printReceipt("Gcash", transactionNumber, accountNumber);
    }
    
    public static void paymentBankSummary() {
        printReceipt("Bank", transactionNumber, accountNumber);
    }
    
    // Helper method to print receipt
    private static void printReceipt(String paymentMethod, String transactionNum, String accountNum) {
        StringBuilder receipt = new StringBuilder();
        receipt.append(RECEIPT_HEADER).append("\n");
        receipt.append("\t\t\t\tPayment Receipt\n");
        receipt.append(RECEIPT_SEPARATOR).append("\n");
        receipt.append("Receipt# 0001\n\n");
        receipt.append("Name: ").append(customerName).append("\n\n");
        receipt.append(String.format("Amount Paid: PHP%.2f%n", userPayment));
        
        if (transactionNum != null && accountNum != null) {
            receipt.append(String.format("%s Transaction #: %s%n", paymentMethod, transactionNum));
            receipt.append(String.format("%s Acc. Number: %s%n", paymentMethod, accountNum));
        }
        
        receipt.append("Payment Method: ").append(paymentMethod).append("\n\n");
        receipt.append("Description: Enrollment Fee\n\n");
        receipt.append("Thank you for enrolling!\n");
        receipt.append(RECEIPT_SEPARATOR).append("\n");
        receipt.append(RECEIPT_HEADER);
        
        System.out.println(receipt.toString());
    }
    
    // Helper method for float input
    private static float getFloatInput() {
        while (true) {
            try {
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}