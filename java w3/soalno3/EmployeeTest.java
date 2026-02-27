public class EmployeeTest {
    public static void main(String[] args) {
        // Mendeklarasikan dan mengalokasikan array untuk 3 objek Employee
        Employee[] staff = new Employee[3];

        // Inisialisasi data karyawan
        staff[0] = new Employee("Antonio Rossi", 2000000, 1, 10, 1989);
        staff[1] = new Employee("Maria Bianchi", 2500000, 1, 12, 1991);
        staff[2] = new Employee("Isabel Vidal", 3000000, 1, 11, 1993);

        // Menaikkan gaji setiap staf sebesar 5%
        for (int i = 0; i < 3; i++) {
            staff[i].raiseSalary(5);
        }

        // Mencetak data dari setiap staf
        System.out.println("===== Data Karyawan (setelah kenaikan 5%) =====");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // ===== Memanggil metode compare =====
        System.out.println("\n===== Uji Metode compare() =====");

        int result01 = staff[0].compare(staff[1]);
        System.out.println("staff[0] vs staff[1] (Antonio vs Maria): " + result01
                + " -> " + interpretCompare(result01));

        int result10 = staff[1].compare(staff[0]);
        System.out.println("staff[1] vs staff[0] (Maria vs Antonio): " + result10
                + " -> " + interpretCompare(result10));

        int result02 = staff[0].compare(staff[2]);
        System.out.println("staff[0] vs staff[2] (Antonio vs Isabel): " + result02
                + " -> " + interpretCompare(result02));

        // Membandingkan karyawan dengan dirinya sendiri
        int resultSame = staff[0].compare(staff[0]);
        System.out.println("staff[0] vs staff[0] (Antonio vs Antonio): " + resultSame
                + " -> " + interpretCompare(resultSame));

        // ===== Uji Shell Sort =====
        System.out.println("\n===== Sebelum Shell Sort (berdasarkan gaji) =====");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }

        // Mengurutkan menggunakan shell_sort dari kelas Sortable
        Sortable.shell_sort(staff);

        System.out.println("\n===== Setelah Shell Sort (berdasarkan gaji) =====");
        for (int i = 0; i < 3; i++) {
            staff[i].print();
        }
    }

    // Helper method untuk menginterpretasikan hasil compare
    private static String interpretCompare(int result) {
        if (result < 0)
            return "gaji lebih kecil";
        if (result > 0)
            return "gaji lebih besar";
        return "gaji sama";
    }
}
