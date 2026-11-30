package jjj;

import java.util.Scanner;

public class 运算符 {
    static void main(String[] args) {
        /*算术运算符
        * */
        int a =10;
        int b =3;

        System.out.println(a + b);//加
        System.out.println(a - b);//减
        System.out.println(a * b);//乘
        System.out.println(a / b);//除 整数相除 还是整数 就是商
        System.out.println(a % b);//取余 10 / 3 余1

        /*小数计算*/
        System.out.println("小数运算");
        double c =10.0;
        double d =3.0;

        System.out.println(c + d);
        System.out.println(c - d);
        System.out.println(c * d);
        System.out.println(c / d);//计算机中，小数参与计算 是有可能不精确的
        System.out.println(c % d);

     /*数值拆分*/
     //需求
        //键盘录入一个三位数，将其百位、十位、个位分别输出
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数");
//        Alt + p ai强制生成代码
        int num = sc.nextInt();
        System.out.println(num);
//        拆分
//        数字拆分公式
        /*个位：数值 % 10
        * 十位：数值 / 10 % 10
        * 百位：数值 / 100 % 10*/
        int 个 = num % 10;
        System.out.println(个);//个位
        int shi = num / 10 % 10;
        System.out.println(shi);//十位
        int bai = num / 100 % 10;
        System.out.println(bai);//百位

//        *算术运算符的三种情况
//        * 数字运算
        //不同运算形式 类型不一样不能运算 需要转化成同类型的才能一个运算
        //隐式转换 从小到大 byte < short < int < long < float < double
        /*二进制
        * byte 00000000 0*8 a0
        * short a0*2
        * int a0*4 其余同理指数级增长*/
        byte a1 = 1;
        byte a2 = 2;
        int a3 = a1 + a2;//底层转换为 byte + byte = int 结果转int
        System.out.println(a3);

        byte b1 = 3;
        double b2 = 4;
        double b3 = b1 + b2;//底层转换为byte<double byte = int，int<double，int = double；
        System.out.println(b3);
        //强制转换 有可能导致精度丢失 要自己动手
        //格式 目标数据 变量名 = (目标数据)被强制转换的数据
        int c1 = 10;
        byte c2 = (byte) c1;
        System.out.println(c2);

        byte d1 = 10;
        byte d2 = 20;
        byte d3 = (byte)(d1 + d2);//强制转换(d1 + d2)
        System.out.println(d3);
//        * 字符运算
        //查ASCII码表，实现大小写之间的之间的转化
        //定义变量记录大写字符'A'
        char e1 = 'A';
        //转换成小写
        char e2 = (char)(e1 + 32);
        System.out.println(e2);
//        * 字符串运算
        //字符串只有'+'操作
        //任意数据 + 字符串都是拼接操作，并产生一个新的字符串
        System.out.println(10 + 8 + "岁");

//        自增自减运算符
//        ++ 变量值 + 1
//        -- 变量值 - 1
        int f1 = 10;
        f1 ++;      //f1 = f1 + 1
        System.out.println(f1); //f1 = 11

//        逻辑运算符
//        多个要求同时成立 &与/而且  |或者 ！非/取反

        /*键盘输入一个整数 判断整数是否在1~10之间
        *键盘输入一个整数 判断整数是否不在1~10之间*/

    }
}
