public class BelanjaBarang {
    
}
public class BelanjaBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        System.out.println("Sabun Mandi");
         String SabunMandi = input.next();
        System.out.println("Rp. 15000");
        double hargaSabun = input.nextDouble();
        System.out.println("Buku Tulis");
        String BukuTulis = input.next();
        System.out.println("Rp. 5400");
        double hargaBuku = input.nextDouble();

        System.out.println("Barang yang dibeli : Sabun Mandi dan Buku Tulis");
        System.out.println("Harga Sabun Mandi: Rp. 150000" + hargaSabun);
        System.out.println("Harga Buku Tulis: Rp. 5400" + hargaBuku);
    }
}