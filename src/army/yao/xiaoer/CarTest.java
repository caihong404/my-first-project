package army.yao.xiaoer;

import java.util.Scanner;

public class CarTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Car[] arr = new Car[3];
        for (int i = 0; i < arr.length; i++) {
            Car c = new Car();
            System.out.println("请输入车的品牌");
            String bound = sc.next();
            c.setBound(bound);
            System.out.println("请输入车的价格");
            int price = sc.nextInt();
            c.setPrice(price);
            System.out.println("请输入车的颜色");
            String color = sc.next();
            c.setColor(color);

            arr[i] = c;

        }


        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            Car car = arr[i];
            System.out.println(car.getBound()+","+car.getPrice()+","+ car.getColor());
            sum += car.getPrice();

        }
        int avg = sum / arr.length;
        System.out.println("平均价格是"+avg);
    }



}
