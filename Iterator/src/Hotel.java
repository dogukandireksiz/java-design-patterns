import java.util.ArrayList;

//Model Class
public class Hotel {
    private String name;
    public Hotel(String name){
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}

//Iterator Interface
interface InnjoyIterator{
    boolean hasNext();
    Hotel next();
}

//Collection Interface
interface InnJoyCollection{
    InnjoyIterator createIterator();
}

//Concrete Collection
class HotelCatalog implements InnJoyCollection{
    ArrayList<Hotel> hotels = new ArrayList<>(5);



    public void addHotel(String name){
        hotels.add(new Hotel(name));
    }

    @Override
    public InnjoyIterator createIterator() {
        return new HotelCatalogIterator(hotels);
    }
}

//Concrete Iterator
class HotelCatalogIterator implements InnjoyIterator{
    ArrayList<Hotel> hotels;
    int position = 0;
    public HotelCatalogIterator(ArrayList<Hotel> hotels){
        this.hotels = hotels;
    }

    @Override
    public boolean hasNext() {
        if(position < hotels.size()){
            return true;
        }
        return false;
    }

    @Override
    public Hotel next() {
        if(!hasNext()){
            return null;
        }
        Hotel currentHotel = hotels.get(position);
        position++;
        return  currentHotel;
    }
}



class BoutiqueHotelCatalog implements InnJoyCollection{
    Hotel[] hotels = new Hotel[4];

    int index = 0;

    void addHotel(String name){
        if(index < hotels.length){
            hotels[index] = new Hotel(name);
            index++;
        }else{
            System.out.println("Katalog dolu, yeni otel eklenemez" + name);
        }


    }

    @Override
    public InnjoyIterator createIterator() {
        return new BoutiqueHotelIterator(hotels);
    }
}

class BoutiqueHotelIterator implements InnjoyIterator{
    Hotel[] hotels;
    int index = 0;
    public BoutiqueHotelIterator(Hotel[] hotels){
        this.hotels = hotels;
    }

    @Override
    public boolean hasNext() {
        if(index < hotels.length && hotels[index] != null){
            return true;
        }
        return false;
    }

    @Override
    public Hotel next() {
        if(!hasNext() || hotels[index] == null){
            return null;
        }
        Hotel current = hotels[index];
        index++;
        return current;
    }
}