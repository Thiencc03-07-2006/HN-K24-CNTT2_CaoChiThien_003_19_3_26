package presenntation;

import business.CustomerBusiness;

import java.util.Scanner;

public class CustomerManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CustomerBusiness customerBusiness = new CustomerBusiness();
        customerBusiness.getCustomerList();
        int choose;
        while (true) {
            System.out.print("""
                    ***************QUAN LY KHACH HANG***************
                    1. Hien thi danh sach toan bo khac hang theo ma
                    2. Them moi khach hang
                    3. Cap nhat thong tin khach hang theo ma
                    4. Xoa khach hang theo ma
                    5. Tim kiem khach hang theo ten
                    6. Loc khach hang theo loai
                    7. Sap xep khac hang theo ten tang dan
                    8. Thoat
                    Lua chon cua ban:""");
            choose = Integer.parseInt(sc.nextLine());
            switch (choose) {
                case 1:
                    if (customerBusiness.getCustomerList() == null || customerBusiness.getCustomerList().isEmpty()) {
                        System.out.println("Danh sach trong");
                        break;
                    }
                    customerBusiness.showList();
                    break;
                case 2:
                    int chooseYN;
                    do {
                        customerBusiness.addCustomer(sc);
                        System.out.println("""
                                Ban co muon them tiep khong:
                                1. Co
                                Khac. Khong""");
                        chooseYN = Integer.parseInt(sc.nextLine());
                    } while (chooseYN == 1);
                    break;
                case 3:
                    System.out.print("Moi nhap id can cap nhat: ");
                    String id = sc.nextLine();
                    customerBusiness.upadateCustomer(sc, id);
                    break;
                case 4:
                    System.out.print("Moi nhap id can xoa: ");
                    String idDelete = sc.nextLine();
                    customerBusiness.deleteCustomer(idDelete);
                    break;
                case 5:
                    System.out.println("Moi nhap ten can tim: ");
                    String name = sc.nextLine();
                    customerBusiness.findByName(name);
                    break;
                case 6:
                    System.out.print("""
                            Moi chon kieu:
                            1. Ca nhan
                            2. Doanh nghiep
                            3. Uu dai
                            """);
                    int type = Integer.parseInt(sc.nextLine());
                    customerBusiness.filterByType(type);
                    break;
                case 7:
                    customerBusiness.sordList();
                    break;
                case 8:
                    return;
                default:
                    System.out.println("Vui long nhap tu 1-8");
                    break;
            }
        }

    }
}
