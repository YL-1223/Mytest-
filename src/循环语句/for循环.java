package 循环语句;

public class for循环 {
    static void main(String[] args) {
        /*循环条件
         * 开始条件 初始化语句
         * 结束条件 条件判断语句
         * 控制开关 条件控制语句
         * 重复执行的代码 循环体语句*/

//        for循环
        /*for (初始化语句;条件判断语句;条件控制语句){
        循环体语句
        }*/

//        实现游戏中连续跳跃10次 用输出语句模拟跳跃的逻辑
        for (int i = 1; i <= 10; i++) { //初始化语句只执行一次  
            System.out.println("跳跃");
        }/*执行流程 先初始化语句 再条件判断语句 结果成立就执行循环体语句 不成立就结束循环
        执行条件控制语句 回到条件判断语句重复*/

//        for循环算法
        //数列之和
        /*打印1 ~ 5 打印5 ~ 1*/
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }for (int i = 5; i >= 1; i-- ) {
            System.out.println("i = " + i);
        }

        //求和 求1~5的和
        //累加思想
        int num = 0;
        for (int i = 1; i <= 5; i++){
            num += i;
        }System.out.println("num = " + num);

        // 求偶数和
        //求1~100之间的偶数和
        for (int i = 0; i <= 100; i += 2){
            num += i;
        }System.out.println("num = " + num);
    }
}
