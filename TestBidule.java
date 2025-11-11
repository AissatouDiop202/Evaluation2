
public class TestBidule {
    public static void main(String[] args) {
        Bidule b1 = new BiduleImp1();
        b1.put("Salut");
        System.out.println("BiduleImp1 map(4) = " + b1.map(4));
        System.out.println("BiduleImp1 combine(3,2) = " + b1.combine(3, 2));

        Bidule b2 = new BiduleImp2();
        b2.put("Bonjour");
        System.out.println("BiduleImp2 map(9) = " + b2.map(9));
        System.out.println("BiduleImp2 combine(10,5) = " + b2.combine(10, 5));

        Bidule b3 = new BiduleImp3();
        b2.put("Bonjour");
        System.out.println("BiduleImp2 map(9) = " + b3.map(7));
        System.out.println("BiduleImp2 combine(10,5) = " + b2.combine(11, 6));

        Bidule b4 = new BiduleImp4();
        b2.put("Bonjour");
        System.out.println("BiduleImp2 map(9) = " + b3.map(8));
        System.out.println("BiduleImp2 combine(10,5) = " + b2.combine(14, 8));

        // Pour tester le get() spécifique aux classes concrètes :
        System.out.println("Contenu sauvegardé dans BiduleImp1 : " + ((BiduleImp1)b1).get());
        System.out.println("Contenu sauvegardé dans BiduleImp2 : " + ((BiduleImp2)b2).get());
        System.out.println("Contenu sauvegardé dans BiduleImp1 : " + ((BiduleImp1)b3).get());
        System.out.println("Contenu sauvegardé dans BiduleImp2 : " + ((BiduleImp2)b4).get());

    }
}
