import java.util.ArrayList;
import java.util.Collections;

public class DemoArrayList {
    public static void main(String[] args) {

        ArrayList<Customer> customers = new ArrayList<>(2);

        Customer customer1 = new Customer(1, "Zakia");
        Customer customer2 = new Customer(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        System.out.println(" === Data awal ===");
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        customers.add(new Customer(4, "Cica"));

        System.out.println("\n === Setelah tambah Cica (di akhir) ===");
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        customers.add(2, new Customer(100, "Rosa"));

        System.out.println("\n=== Setelah add(2, Rosa) - index mulai dari 0 ===");
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== indexOf(customer2) ===");
        System.out.println(customers.indexOf(customer2));
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== get(1) lalu ubah nama ===");
        Customer customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== addAll newCustomers ===");
        ArrayList<Customer> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer(201, "Della"));
        newCustomers.add(new Customer(202, "Victor"));
        newCustomers.add(new Customer(203, "Sarah"));

        customers.addAll(newCustomers);
        for (Customer cust : customers) {
            System.out.println(cust.toString());
        }

        System.out.println("\n=== Print customers langsung ===");
        System.out.println(customers);

        System.out.println("\n=== Sorting: daftarSiswa (String) ===");
        ArrayList<String> daftarSiswa = new ArrayList<>();
        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");
        Collections.sort(daftarSiswa);
        System.out.println(daftarSiswa);

        System.out.println("\n=== customers berdasarkan name ===");
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println(customers);
    }
}