package jjj;

import java.util.Scanner;

public class 三元运算符 {
//    三元运算符
    /*格式
    * 关系表达式？表达式1:表达式2;
    * 计算规则
    *                      成立(true) ---- 表达式1
    * 先计算关系表达式的值   不成立(false) ---- 表达式2*/
    static void main(String[] args) {
        Scanner a1 = new Scanner(System.in);
//      键盘录入两个整数，获取其中较大的值
        System.out.println("请输入数字b1");
        int b1 = a1.nextInt();
        System.out.println("请输入数字b2");
        int b2 = a1.nextInt();
        System.out.println(b1 > b2 ? b1: b2);
//运算符优先级 () 优先一切

    }

}
