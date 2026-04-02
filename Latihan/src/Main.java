public class Main {
    public static void main(String[] args) {

        Karyawan k1 = new Karyawan("K001", "Budi");
        k1.setDepartemen("IT");
        k1.setGajiPokok(-5000000);
        k1.setGajiPokok(5000000);
        k1.tampilkanDataKaryawan();
    }
}