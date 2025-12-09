package army.yao;

public class GameTest {
    public static void main(String[] args) {
        //创建两个对象
        Game g1 = new Game("修之魔",100, '男');
        Game g2 = new Game("雷之善",100,'女' );
        //展示角色信息
        g1.showNameInfo();
        System.out.println("----------");
        g2.showNameInfo();
        System.out.println("----------");
        //引用方法
        while (true){
            //g1开始攻击g2
            g1.attack(g2);
            if (g2.getBlood() == 0){
                System.out.println(g1.getName()+"KO了"+g2.getName());
                break;
            }
            g2.attack(g1);
            if (g1.getBlood() == 0){
                System.out.println(g2.getName()+"KO了"+g1.getName());
                break;
            }
        }
    }
}
