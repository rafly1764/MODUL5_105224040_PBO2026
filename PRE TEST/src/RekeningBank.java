public class RekeningBank {
    public static void main(String[] args) {

        Main rek = new Main("123456", 100000);
        System.out.println("Nomor Rekening: " + rek.getNomorRekening());
        System.out.println("Saldo: " + rek.getSaldo());
        rek.setSaldo(50000);
        System.out.println("Saldo baru: " + rek.getSaldo());
        rek.setSaldo(-1000);
        System.out.println("Saldo akhir: " + rek.getSaldo());
    }
}