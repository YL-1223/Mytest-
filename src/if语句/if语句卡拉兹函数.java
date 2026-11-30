package if语句;

import java.util.Scanner;

public class if语句卡拉兹函数 {
    static void main(String[] args) {
        Scanner a1 = new Scanner(System.in);
        System.out.println("请输入一个数，定义为n");
        double n = a1.nextByte();
        double b = 0;
        if(n % 2 == 1){
            System.out.println(n + "为奇数");
            b = 3 * n + 1;
            System.out.println("输出:" + b);
        } else if (n % 2 == 0) {
            System.out.println(n + "为偶数");
            b = n / 2;
            System.out.println("输出:" + b);
        }
    }
}
