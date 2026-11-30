package jjj;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class 键盘录入 {
    static void main(String[] args) {
//        键盘录入：用键盘控制变量数据
//        找Scanner
//        写法固定

        Scanner sc = new Scanner (System.in);
//        让Scanner干活
//        接受键盘录入的整数
        int num = sc.nextInt();
        System.out.println(num);
//        接受键盘录入的小数
        double ntt = sc.nextDouble();
        System.out.println(ntt);
//        接受键盘录入的字符串
        String src = sc.next();
        System.out.println(src);
    }
}
