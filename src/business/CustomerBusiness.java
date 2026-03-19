package business;

import entity.Customer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CustomerBusiness {
    List<Customer> customerList;

    public List<Customer> getCustomerList() {
        if (customerList == null) {
            customerList = new ArrayList<>();
        }
        return customerList;
    }

    public void showList() {
        System.out.printf("%-5s | %-20s | %-20s | %-15s | %-15s | %-15s\n", "ID", "Ten", "Email", "Phone", "Loai", "Ngay dang ky");
        for (Customer customer : customerList) {
            System.out.println("----- | -------------------- | -------------------- | --------------- | --------------- | ---------------");
            customer.displayData();
        }
    }

    public void addCustomer(Scanner sc) {
        Customer newCustomer = new Customer();
        newCustomer.inputData(sc);
        if (customerList.stream().anyMatch(e -> e.getCustomerId().equalsIgnoreCase(newCustomer.getCustomerId()) || e.getEmail().equalsIgnoreCase(newCustomer.getEmail()))) {
            System.out.println("Ma khach hang hoac email da ton tai");
            return;
        }
        customerList.add(newCustomer);
    }

    public void upadateCustomer(Scanner scanner, String id) {
        for (Customer customer : customerList) {
            if (customer.getCustomerId().equals(id)) {
                System.out.print("Moi nhap ten: ");
                String name = scanner.nextLine();
                System.out.print("Moi nhap email: ");
                String email = scanner.nextLine();
                System.out.print("Moi nhap phone: ");
                String phone = scanner.nextLine();
                System.out.print("""
                        Moi nhap chon kieu:
                        1. Ca nhan
                        2. Doanh nghiep
                        3. Uu dai
                        """);
                int type = Integer.parseInt(scanner.nextLine());
                if (!name.isEmpty())
                    customer.setCustomerName(name);
                if (!email.isEmpty())
                    customer.setEmail(email);
                if (!phone.isEmpty())
                    customer.setPhone(phone);
                customer.setCustomerType(type == 1 ? "Ca nhan" : type == 2 ? "Doanh nghiep" : "Uu dai");
                return;
            }
        }
        System.out.println("Id khong ton tai");
    }

    public void deleteCustomer(String id) {
        for (int i = 0; i < customerList.size(); i++) {
            if (customerList.get(i).getCustomerId().equals(id)) {
                customerList.remove(i);
                return;
            }
        }
        System.out.println("Khong tim thay");
    }

    public void findByName(String key) {
        System.out.printf("%-5s | %-20s | %-20s | %-15s | %-15s | %-15s\n", "ID", "Ten", "Email", "Phone", "Loai", "Ngay dang ky");
        customerList.stream().filter(e -> e.getCustomerName().toLowerCase().contains(key.toLowerCase())).forEach(e -> {
            System.out.println("----- | -------------------- | -------------------- | --------------- | --------------- | ---------------");
            e.displayData();
        });
        System.out.println("Tong so: " + customerList.stream().filter(e -> e.getCustomerName().toLowerCase().contains(key.toLowerCase())).count());
    }

    public void sordList() {
        System.out.printf("%-5s | %-20s | %-20s | %-15s | %-15s | %-15s\n", "ID", "Ten", "Email", "Phone", "Loai", "Ngay dang ky");
        customerList.stream().sorted((a, b) -> a.getCustomerName().compareTo(b.getCustomerName())).forEach(e -> {
            System.out.println("----- | -------------------- | -------------------- | --------------- | --------------- | ---------------");
            e.displayData();
        });
    }

    public void filterByType(int type) {
        System.out.printf("%-5s | %-20s | %-20s | %-15s | %-15s | %-15s\n", "ID", "Ten", "Email", "Phone", "Loai", "Ngay dang ky");
        customerList.stream().filter(e -> e.getCustomerType().equals(type == 1 ? "Ca nhan" : type == 2 ? "Doanh nghiep" : "Uu dai")).forEach(e -> {
            System.out.println("----- | -------------------- | -------------------- | --------------- | --------------- | ---------------");
            e.displayData();
        });
    }
}
