package 选择语句;

import jjj.运算符;

import java.util.Scanner;

public class switch语句 {
    /*选择语句，把所有选择一一列举出来，根据不同的条件任选其一
    * 格式
    * switch (表达式) {
    *     case 值1:
    *         语句体1;
    *         break;
    *     case 值2:
    *         语句体2;
    *         break;
    *     default :
    *         语句体n;
    *          break;
    * }
    *
    * 首先计算表达式的值
    * 依次和case后面的值进行比较，如果有对应的值，就会执行相应的语句，在执行过程中，遇到break就会结束
    * 如果所有case后面的值都不匹配，就会执行default里面的语句体，然后结束整个switch语句
    * */
    static void main(String[] args) {
        Scanner a1 = new Scanner(System.in);
        System.out.println("请输入星期");

        int week = a1.nextInt();
//表达式:结果(字符/整数byte short int/枚举/字符串)
        /*case : 被匹配的值 只能是真实数据 且值不允许重复 */
        switch (week){
            case 1:
                System.out.println("你好");
                break;
            case 2:
                System.out.println("不好");
                break;
            case 3:
                System.out.println("bbb");
                break;
            case 4:
                System.out.println("星期四");
                break;
            case 5:
                System.out.println("星期五");
                break;
            case 6:
                System.out.println("星期六");
                break;
            case 7:
                System.out.println("星期七");
                break;
            default :
                System.out.println("看来很遗憾");
                break;
        }

    }
}
