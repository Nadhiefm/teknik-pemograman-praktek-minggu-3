public class TestShape {
    public static void main(String[] args) {
        // ===== Uji Kelas Shape =====
        System.out.println("===== Uji Kelas Shape =====");
        Shape s1 = new Shape();
        System.out.println("Objek Shape s1 (konstruktor tanpa argumen):");
        System.out.println("  toString(): " + s1);
        System.out.println("  Warna: " + s1.getColor());
        System.out.println("  Terisi: " + s1.isFilled());

        Shape s2 = new Shape("red", false);
        System.out.println("\nObjek Shape s2 (konstruktor dengan argumen \"red\", false):");
        System.out.println("  toString(): " + s2);
        s2.setColor("blue");
        s2.setFilled(true);
        System.out.println("  Setelah setColor(\"blue\") dan setFilled(true):");
        System.out.println("  Warna: " + s2.getColor());
        System.out.println("  Terisi: " + s2.isFilled());
        System.out.println("  toString(): " + s2);

        // ===== Uji Kelas Circle =====
        System.out.println("\n===== Uji Kelas Circle =====");
        Circle c1 = new Circle();
        System.out.println("Objek Circle c1 (konstruktor tanpa argumen):");
        System.out.println("  toString(): " + c1);
        System.out.println("  Jari-jari: " + c1.getRadius());
        System.out.println("  Luas: " + c1.getArea());
        System.out.println("  Keliling: " + c1.getPerimeter());

        Circle c2 = new Circle(5.0);
        System.out.println("\nObjek Circle c2 (konstruktor dengan radius=5.0):");
        System.out.println("  toString(): " + c2);

        Circle c3 = new Circle(3.5, "yellow", false);
        System.out.println("\nObjek Circle c3 (konstruktor dengan radius=3.5, warna=\"yellow\", terisi=false):");
        System.out.println("  toString(): " + c3);
        c3.setRadius(10.0);
        System.out.println("  Setelah setRadius(10.0):");
        System.out.println("  Jari-jari: " + c3.getRadius());
        System.out.println("  Luas: " + c3.getArea());
        System.out.println("  Keliling: " + c3.getPerimeter());

        // ===== Uji Kelas Rectangle =====
        System.out.println("\n===== Uji Kelas Rectangle =====");
        Rectangle r1 = new Rectangle();
        System.out.println("Objek Rectangle r1 (konstruktor tanpa argumen):");
        System.out.println("  toString(): " + r1);
        System.out.println("  Lebar (width): " + r1.getWidth());
        System.out.println("  Panjang (length): " + r1.getLength());
        System.out.println("  Luas: " + r1.getArea());
        System.out.println("  Keliling: " + r1.getPerimeter());

        Rectangle r2 = new Rectangle(4.0, 6.0);
        System.out.println("\nObjek Rectangle r2 (konstruktor dengan width=4.0, length=6.0):");
        System.out.println("  toString(): " + r2);

        Rectangle r3 = new Rectangle(3.0, 5.0, "orange", true);
        System.out.println(
                "\nObjek Rectangle r3 (konstruktor dengan width=3.0, length=5.0, warna=\"orange\", terisi=true):");
        System.out.println("  toString(): " + r3);
        r3.setWidth(8.0);
        r3.setLength(12.0);
        System.out.println("  Setelah setWidth(8.0) dan setLength(12.0):");
        System.out.println("  Lebar: " + r3.getWidth() + ", Panjang: " + r3.getLength());
        System.out.println("  Luas: " + r3.getArea());
        System.out.println("  Keliling: " + r3.getPerimeter());

        // ===== Uji Kelas Square =====
        System.out.println("\n===== Uji Kelas Square =====");
        Square sq1 = new Square();
        System.out.println("Objek Square sq1 (konstruktor tanpa argumen):");
        System.out.println("  toString(): " + sq1);
        System.out.println("  Sisi: " + sq1.getSide());
        System.out.println("  Luas: " + sq1.getArea());
        System.out.println("  Keliling: " + sq1.getPerimeter());

        Square sq2 = new Square(5.0);
        System.out.println("\nObjek Square sq2 (konstruktor dengan side=5.0):");
        System.out.println("  toString(): " + sq2);

        Square sq3 = new Square(7.0, "purple", false);
        System.out.println("\nObjek Square sq3 (konstruktor dengan side=7.0, warna=\"purple\", terisi=false):");
        System.out.println("  toString(): " + sq3);

        // Uji bahwa setWidth dan setLength menjaga geometri persegi
        System.out.println("\n--- Uji Geometri Persegi ---");
        sq2.setWidth(9.0);
        System.out.println("Setelah sq2.setWidth(9.0):");
        System.out.println("  Lebar: " + sq2.getWidth() + ", Panjang: " + sq2.getLength());
        System.out.println("  Sisi: " + sq2.getSide());

        sq2.setLength(12.0);
        System.out.println("\nSetelah sq2.setLength(12.0):");
        System.out.println("  Lebar: " + sq2.getWidth() + ", Panjang: " + sq2.getLength());
        System.out.println("  Sisi: " + sq2.getSide());

        sq2.setSide(4.0);
        System.out.println("\nSetelah sq2.setSide(4.0):");
        System.out.println("  Sisi: " + sq2.getSide());
        System.out.println("  Luas: " + sq2.getArea());
        System.out.println("  Keliling: " + sq2.getPerimeter());
        System.out.println("  toString(): " + sq2);

        // Kesimpulan
        System.out.println("\n===== Kesimpulan =====");
        System.out.println("Square TIDAK perlu meng-override getArea() dan getPerimeter()");
        System.out.println("karena method dari Rectangle sudah bekerja dengan benar");
        System.out.println("(width dan length selalu sama pada Square).");
        System.out.println("setWidth() dan setLength() HARUS di-override agar");
        System.out.println("width dan length selalu berubah bersamaan.");
    }
}
