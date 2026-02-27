public class ManagerTest {
    public static void main(String[] args) {
        // Mendeklarasikan dan mengalokasikan array untuk 3 objek Employee
        Employee[] staff = new Employee[3];

        // Mengisi array dengan kombinasi Employee dan Manager (Polimorfisme)
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Manager("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);

        // Menaikkan gaji semua staf sebesar 5%
        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
        }

        // Mencetak data setiap staf
        System.out.println("===== Data Staf (setelah kenaikan 5%) =====");
        System.out.println("(Maria adalah Manager, mendapat bonus tambahan berdasarkan masa kerja)");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // ===== Uji compare dengan Manager =====
        System.out.println("\n===== Uji compare() dengan Manager =====");
        int result = staff[0].compare(staff[1]);
        System.out.println("staff[0] vs staff[1] (Employee vs Manager): " + result
                + " -> " + (result < 0 ? "gaji lebih kecil" : result > 0 ? "gaji lebih besar" : "gaji sama"));

        // ===== Uji Shell Sort dengan campuran Employee dan Manager =====
        System.out.println("\n===== Sebelum Shell Sort =====");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        Sortable.shell_sort(staff);

        System.out.println("\n===== Setelah Shell Sort (urut berdasarkan gaji) =====");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // ===== Penjelasan Instruksi 2 =====
        System.out.println("\n===================================================");
        System.out.println("JAWABAN INSTRUKSI 2:");
        System.out.println("===================================================");
        System.out.println("Pertanyaan: class Manager extends Employee extends Sortable");
        System.out.println("  -> Apakah itu akan berhasil?");
        System.out.println("");
        System.out.println("JAWABAN: TIDAK. Java tidak mendukung multiple inheritance");
        System.out.println("(pewarisan ganda) untuk class. Sintaks 'extends A extends B'");
        System.out.println("tidak valid di Java.");
        System.out.println("");
        System.out.println("SOLUSI: Karena Employee sudah extends Sortable, maka Manager");
        System.out.println("yang extends Employee OTOMATIS mewarisi Sortable juga.");
        System.out.println("Jadi cukup: class Manager extends Employee");
        System.out.println("Manager sudah bisa menggunakan compare() dan shell_sort()");
        System.out.println("yang diwarisi dari Employee -> Sortable.");
        System.out.println("===================================================");
    }
}
