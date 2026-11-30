package jjj;

import java.util.Scanner;

public class 短路逻辑运算符高效学习 {
//平常的逻辑运算符效率有点低
//短路逻辑运算符就是提升效率的


    //短路逻辑运算符
    /*  && 短路 与，a > 1 && a < 10 左边为false，右边不执行 一边错误
     *   || 短路 或，a < 1 || a > 10 左边为ture,右边不执行，一边正确*/
//    回文数，对称性，12321

//    回文数鉴定
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入一个四位整数");
        int a1 = sc.nextInt();
        //数字拆分
        int ge = a1 % 10;
        int shi = a1 / 10 % 10;
        int bai = a1 / 100 % 10;
        int qian = a1 / 1000 % 10;
        System.out.println(ge);
        System.out.println(shi);
        System.out.println(bai);
        System.out.println(qian);
        //判断是否为回文数
        boolean b1 = ge == qian && shi == bai;
        System.out.println("判断你输入的" + a1 + "是不是回文数" + b1);
        tt(args);
    }
    static void tt(String[] args) {
        //寻找7的有缘数，定义一个两位整数，只要这个数包含7或7的倍数 ，那就是7的有缘数。

//    定义一个两位数
        int c1 = 71;
        int ge1 = c1 % 10;
        int shi2 = c1 / 10;

        boolean c2 = ge1 == 7 || shi2 == 7 || c1 % 7 == 0;
        System.out.println(c2);
    }
//static void 方法名 (数据类型，暗号(参数名)) {}

    }
