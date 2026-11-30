package if语句;

import java.util.Scanner;

public class 判断语句其他格式 {
    static void main(String[] args) {
        Scanner a1 = new Scanner(System.in);
        System.out.println("请输入你要填写的数字");
        int b = a1.nextInt();
//      注意，一个变量只在它所在的大括号生效
        if (b == 0) {
            System.out.println("不知道");

        } else if (b < 0) {
            System.out.println("还是不知道");
            if (b > -5 && b < -1) {
                System.out.println("在-5 到 -7 之间");
            }else {
                System.out.println("不在区间里");
            }
        } else if (b == 1) {
            System.out.println("buzhidao");
        }else  {
            System.out.println("现在知道了");
        }

        System.out.println("if语句格式基本就这样");
        waimai(args);
    }

    static void waimai(String[] bb) {
        System.out.println("一家店全场九折优惠，另一家满30减10");
        System.out.println("你要买50元烧烤，看那家优惠");
        Scanner a1 = new Scanner(System.in);
        System.out.println("请输入你要填写的数字");
        double s = a1.nextByte();
        System.out.println("请输入你要选择的店铺");
        String b = a1.next();
        if (b =="九折"){
             s = s * 0.9;
            System.out.println("选这家店你要花" + s);
        }else {
            if (s >= 30){
                s = s - 10;
                System.out.println("选这家店你要花" + s);
            }else{
                System.out.println("你要花" + s);
            }
        }
    }
}
