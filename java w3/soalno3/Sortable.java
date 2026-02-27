abstract class Sortable {
    // Metode abstrak compare: membandingkan objek ini dengan objek Sortable lain
    // Mengembalikan -1 jika this < b, 0 jika this == b, 1 jika this > b
    public abstract int compare(Sortable b);

    // Shell sort: mengurutkan array Sortable
    public static void shell_sort(Sortable[] a) {
        int n = a.length;
        int gap = n / 2;

        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                Sortable temp = a[i];
                int j = i;
                while (j >= gap && a[j - gap].compare(temp) > 0) {
                    a[j] = a[j - gap];
                    j -= gap;
                }
                a[j] = temp;
            }
            gap /= 2;
        }
    }
}
