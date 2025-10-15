public class HelloWorld {
    public static void main(String[] args) {
        penjumlahan jumlah = new penjumlahan();
        pengurangan kurang = new pengurangan();
        perkalian kali = new perkalian();
        pembagian bagi = new pembagian();
        kuadrat pangkat2 = new kuadrat();
        perakaran akar = new perakaran();

    }

    private static class penjumlahan {

        public penjumlahan() {
            System.out.println("hasil dari penjumlahan");
            System.out.println(2+5);
        }
    }

    private static class pengurangan {

        public pengurangan() {
            System.out.println("hasil dari pengurangan");
            System.out.println(2-3);
        }
    }

    private static class perkalian {

        public perkalian() {
            System.out.println("hasil dari perkalian");
            System.out.println(5*4);
        }
    }

    private static class pembagian {
        public pembagian() {
            System.out.println("hasil dari pembagian");
            System.out.println(9/3);
        }
    }

    private static class kuadrat {
        public kuadrat() {
            System.out.println("hasil dari kuadrat");
            int z=4;
            System.out.println(z*z);
        }
    }

    private static class perakaran {
        public perakaran() {
            System.out.println("hasil dari akar");
            double f=9;
            System.out.println(Math.sqrt(f));
        }
    }

}