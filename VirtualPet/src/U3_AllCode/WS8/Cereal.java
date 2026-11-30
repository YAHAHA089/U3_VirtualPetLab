package U3_AllCode.WS8;

public class Cereal {
    private boolean isOpen;
    private double size;
    private String type;
    public Cereal(double size, String type){
        this.size = size;
        this.type = type;
        this.isOpen = false;
    }
    public double getSize() {
        return size;
    }
    public String getType() {
        return type;
    }
    public boolean getIsOpen() {
        return isOpen;
    }

    public void setSize(double size) {
        this.size = size;
    }

    public void setOpen(boolean open) {
        isOpen = open;
    }

    public void setType(String type) {
        this.type = type;
    }
    public String toString() {
        if (isOpen) {
            return type + ", " + size + " oz, open";
        }
        return type + ", " + size + " oz, not open";
    }
}
