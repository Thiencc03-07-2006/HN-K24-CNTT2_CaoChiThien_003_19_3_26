package entity;

import java.time.LocalDate;
import java.util.Scanner;

public class Customer {
    private String customerId;
    private String customerName;
    private String email;
    private String phone;
    private String customerType;
    private LocalDate registrationDate;

    public Customer(String customerId, String customerName, String email, String phone, String customerType, LocalDate registrationDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.phone = phone;
        this.customerType = customerType;
        this.registrationDate = registrationDate;
    }

    public Customer() {
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Moi nhap Id: ");
        String id = scanner.nextLine();
        System.out.print("Moi nhap ten: ");
        String name = scanner.nextLine();
        System.out.print("Moi nhap email: ");
        String email = scanner.nextLine();
        System.out.print("Moi nhap phone: ");
        String phone = scanner.nextLine();
        System.out.print("""
                Moi chon kieu:
                1. Ca nhan
                2. Doanh nghiep
                3. Uu dai
                """);
        int type = Integer.parseInt(scanner.nextLine());
        setCustomerId(id);
        setCustomerName(name);
        setEmail(email);
        setPhone(phone);
        setCustomerType(type == 1 ? "Ca nhan" : type == 2 ? "Doanh nghiep" : "Uu dai");
        setRegistrationDate(LocalDate.now());
    }

    public void displayData() {
        System.out.printf("%-5s | %-20s | %-20s | %-15s | %-15s | %-15s\n", customerId, customerName, email, phone, customerType, registrationDate);
    }
}
