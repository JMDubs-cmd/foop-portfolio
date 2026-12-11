public class Uniform extends CoopItem {
    private String size;
    
    public Uniform(String name, double price, String size) {
        super(name, price);
        setSize(size);
    }
    
    public String getSize() {
        return size;
    }
    
    public void setSize(String size) {
        this.size = size;
    }
    
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.printf("Size: %s%n", size);
    }
}