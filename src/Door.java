public class Door {
    boolean hasCar;
    boolean isOpen;

    public Door(boolean hasCar, boolean isOpen) {
        this.hasCar = hasCar;
        this.isOpen = isOpen;
    }



    public boolean isOpen() {
        return isOpen;
    }

    public String toString() {
        return "door: " + hasCar +  isOpen;
    }



}
