package jjj;

import java.util.Scanner;

public class 逻辑运算符 {
    //        逻辑运算符
//        多个要求同时成立 &与 而且 (同时满足)  |或者(只满足其中一种) ！非/取反
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*键盘输入一个整数 判断整数是否在1~10之间
         *键盘输入一个整数 判断整数是否不在1~10之间  */
        System.out.println("请输入一个整数，判断整数是否在1~10之间");
        int a1 = sc.nextInt();
        boolean b1 = a1 > 1 & a1 <10;
        System.out.println(b1);

        System.out.println("请输入一个整数，判断整数是否不在1~10之间");
        int a2 = sc.nextInt();
        boolean b2 = a2 <= 1 | a2 >= 10;
        System.out.println(b2);

    }
}
