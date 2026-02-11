class Kucing{
    String nama;
    String ras;
    int usia;

    public Kucing(String namaKucing, String rasKucing, int usiaKucing){
        nama = namaKucing;
        ras = rasKucing;
        usia = usiaKucing;
    }

    public String getInfo(){
        return "nama : " + nama + ", ras: " + ras + ", usia: " + usia + " tahun";
    }

}

public class cingKucing{
    public static void main(String[]args){
        Kucing kucing1 = new Kucing("melly", "anggora", 1);
        System.out.println(kucing1.getInfo());
    }
}
