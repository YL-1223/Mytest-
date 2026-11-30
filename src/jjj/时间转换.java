package jjj;

public class 时间转换 {
    static void main(String[] args) {
        int seconds = 3661;
//        拆分小时数
        System.out.println("输出小时数");
        int hours = seconds / 3600;//3661 / 3600 商1 余61
        System.out.println(hours);
//        拆分分钟数
        System.out.println("输出分钟数");
        int min = seconds % 3600 / 60;//3661 % 3600 / 60 余61 再/60 商1 余1
        System.out.println(min);
//        拆分秒数
        System.out.println("输出秒数");
        int second = seconds % 3600 % 60;//3661 % 3600 % 60 全余 余1
        System.out.println(second);

    }
}
