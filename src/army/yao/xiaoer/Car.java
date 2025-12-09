package army.yao.xiaoer;

public class Car {
   private String bound;
   private int price;
   private String color;

    public Car() {
    }

    public Car(String bound, int price, String color) {
        this.bound = bound;
        this.price = price;
        this.color = color;
    }

    public String getBound() {
        return bound;
    }

    public void setBound(String bound) {
        this.bound = bound;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
}
