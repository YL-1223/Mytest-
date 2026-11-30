package if语句;

import java.util.Scanner;

public class if的第一种格式 {
//    判断语句
    /*格式
    * if (关系表达式) {语句体}*/
//    关系表达式 true > if里语句体 > if下其他语句
//              false > if下其他语句

static void main(String[] args) {
    Scanner a1 = new Scanner(System.in);
    //定义一变量
    System.out.println("请输入您的体温");
    double boby = a1.nextInt();
    //对变量进行判断
    if (36 <= boby & boby < 38) {
        System.out.println("您的体温正常");
    }
    else if (boby < 36 | 38 >= boby) {
        System.out.println("您的体温异常");
    }
    xuetiao(args);
}
//游戏人物血量计算
static void xuetiao(String[] t) {
    Scanner a1 = new Scanner(System.in);
//        定义游戏人物的生命值
        int hp = 200;
//        键盘输入伤害
    System.out.println("请输入角色收到的伤害");
        int juese = a1.nextInt();
//        计算当前血量
        hp = hp - juese;
        if (hp <= 0){
            hp = 1;
        }
        System.out.println("当前游戏人物血量为" + hp);
        System.out.println("请输入技能回复的血量");
        int hu = a1.nextInt();
        hp = hp + hu;
        if(hp >= 200){
            hp = 200;
        }
    System.out.println("当前游戏人物血量为" + hp);
        bbb(t);//bbb()中t接上面暗号t
        }

static void bbb(String[] b) {
    /*在上一个总代码中，bbb()中要填总代码中的暗号，告诉它你要启动，
    在bbb()本代码中，暗号是连接下一个总代码的*/
        System.out.println("测试代码，bbb变量名，变量暗号t是启动代码");
        Scanner a1 = new Scanner(System.in);

        System.out.println("判断数字奇数偶数");
        double bb = a1.nextByte();
        if (bb % 2 == 0 & bb != 0) {//!= 不等于
            System.out.println("你输入的数字是偶数");
            System.out.println("bb = " + bb);
        }
        else if (bb % 2 == 1) {
            System.out.println("你输入的数字是奇数");
            System.out.println("bb = " + bb);
        }
        else  {
            System.out.println("你输入的数字非奇非偶");
        }
    }
}
