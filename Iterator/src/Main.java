public class Main {
    public static void main(String[] args) {
//        String[] mybooks = {"yüzüklerin efendisi","Dune","Fahrenheit 451"};
//
//        // koleksiyonu hazırlıyoruz
//        BookShelf shelf = new BookShelf(mybooks);
//
//        // istemci, verilerin dizi olduğunu bilmeden arayüz üzerindeb iterator istiyor
//        Iterator iterator = shelf.createIterator();
//        System.out.println("kitaplar listeleniyor");
//        while(iterator.hasMore()){
//            System.out.println("- " + iterator.getNext());
//        }
        HotelCatalog hotelCatalog = new HotelCatalog();
        hotelCatalog.addHotel("Petek");
        hotelCatalog.addHotel("Palas");
        hotelCatalog.addHotel("Lotus");
        InnjoyIterator iterator = hotelCatalog.createIterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next().getName());
        }
        HotelCatalog hotelCatalog1 = new HotelCatalog();
        hotelCatalog1.addHotel("Boutique Petek");
        hotelCatalog1.addHotel("Boutique Palas");
        hotelCatalog1.addHotel("Boutique Lotus");
        InnjoyIterator boutiqueIterator = hotelCatalog1.createIterator();
        printhotels(boutiqueIterator);



    }

    public static void printhotels(InnjoyIterator iterator){
        while(iterator.hasNext()){
            System.out.println(iterator.next().getName());
        }
    }
}