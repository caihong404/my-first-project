package army.yao.xiaosan;

import java.util.Scanner;
//2025.12.6没打完
//2025，12，9打完，发给刘伟超看了
public class Atm {
    public static void main(String[] args) {
        int username = 123456;
        int userPassword = 123456;
        int saving = 10000;

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        int user = sc.nextInt();
        System.out.println("请输入密码");
        int password = sc.nextInt();

        if (user == username && password == userPassword){
            System.out.println("欢迎来到ATM系统");
            System.out.println("=====================");

            //deposit是存款的英语,withdraw money是取款的英语
            boolean flag = true;
            //在使用的1，2，3功能后返回选择功能界面
            while (flag){
                //每次返回选择功能页面的时候输出提示
                System.out.println();
                System.out.println("输入1查询当前账户余额");
                System.out.println("输入2存款");
                System.out.println("输入3取款");
                System.out.println("输入4退出");
                int num = sc.nextInt();
                switch (num){
                    case 1:{
                        System.out.println("您当前的余额是"+saving);
                        break;
                    }
                    case 2:{
                        System.out.println("请输入您的存款金额");
                        int deposit = sc.nextInt();
                        saving += deposit;
                        System.out.println("您当前的余额是"+saving);
                        break;
                    }
                    case 3:{
                        System.out.println("请输入您的取款金额");
                        int withdraw = sc.nextInt();
                        if (withdraw <= saving){
                            saving -= withdraw;
                            System.out.println("您当前的余额是"+saving);
                        }
                        else {
                            System.out.println("您当前的余额不足");
                        }
                        break;
                    }
                    case 4:{
                        System.out.println("马上返回登录界面");
                        flag = false;
                    }
                }
            }
        }
        else if (user != username){
            System.out.println("您输入的账号错误");
        }
        else if (password != userPassword){
            System.out.println("您输入的密码错误");
        }
    }
}
