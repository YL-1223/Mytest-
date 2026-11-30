package jjj;

import java.util.Scanner;

public class ii {
    static void main(String[] args) {
//        找到Scanner
        Scanner a = new Scanner(System.in);
//        让Scanner干活
        System.out.println("请输入n数字"); //提示输入
        int n = a.nextInt(); //定义交互
        System.out.println("数字" + n); //输出

        System.out.println("请输入b数字");
        double b = a.nextDouble();
        System.out.println("数字" + b);

        double r = n + b ;
        System.out.println("n + b =" + r);

        System.out.println("请输入字符");
        String s = a.next();
//        System.out.println(s);

        System.out.println("请输入食堂数字");
        int 食堂 = a.nextInt();
        System.out.println("食堂=" + 食堂);

//        输出计算
        int result = n + 食堂;
        System.out.println("n + 食堂 =" + result);


        /*运算符*/

//        算术运算符

    }

}
