//Prototype Interface
public interface RoomPrototype {
    HotelRoom cloneRoom();
}

//Concrete Prototype
class HotelRoom implements  RoomPrototype{

    String roomNumber;
    String bedType;
    boolean hasWifi;
    String view;

    public HotelRoom(String roomNumber,String bedType,boolean hasWifi,String view){
        this.roomNumber = roomNumber;
        this.bedType = bedType;
        this.hasWifi = hasWifi;
        this.view = view;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public String getBedType() {
        return bedType;
    }

    public boolean isHasWifi() {
        return hasWifi;
    }

    public String getView() {
        return view;
    }

    @Override
    public HotelRoom cloneRoom() {
        return new HotelRoom(this.roomNumber,this.bedType,this.hasWifi,this.view);
    }

    @Override
    public String toString() {
        return "HotelRoom{" +
                "roomNumber='" + roomNumber + '\'' +
                ", bedType='" + bedType + '\'' +
                ", hasWifi=" + hasWifi +
                ", view='" + view + '\'' +
                '}';
    }


}
