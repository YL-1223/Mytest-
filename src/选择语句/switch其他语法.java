package 选择语句;

import java.util.Scanner;

public class switch其他语法 {
    static void main(String[] args) {
//    default的位置和省略
        /*case和default位置任意 省略:default可以省略仅做保险*/

//    case穿透
        /*如果没有break，就会case穿透 程序不会直接穿透
         * 当多个语句体重复的时候，可以用case穿透节省代码*/
        Scanner a1 = new Scanner(System.in);
        System.out.println("请输入数字");
        int week = a1.nextInt();
        switch (week){
            case 1:
            case 2:
                System.out.println("不好");
                break;
            case 3:
            case 4:
                System.out.println("星期四");
                break;
            case 5:
            case 6:
            case 7:
                System.out.println("星期七");
                break;
            default :
                System.out.println("看来很遗憾");
                break;
        }

//    switch新特性
        /*箭头标签 -> 箭头标签可以理解为break的简写，甚至语句体只有一行的话，可以省略大括号
        * case后面可以写多个值 case 1,2,3
        * switch可以有运行结果 -> switch可以有返回值
        * yield关键字 -> yield关键字可以理解为return，让switch的结果可以被运用*/
        int number = 10;
        String name = switch (number) {
            case 1,2,3 -> {
                yield "一";
            } //1,2,3都能使用
            case 10 -> {
                yield "二";
            }
            default ->{
                yield "没有";
            }
        };
        System.out.println(name);

//    switch和if第三种格式的各自使用场景
    }

}
