package jjj;
class BankAccount {           //封装方法
    String accountNumber;   //方法文件夹  数据类型 + 变量  名  规定文件夹里能装什么数据
    double balance;        //方法文件夹

//     broadcast方法名(数据类型 + 文件夹)
    public void broadcast(String accountNumber, double balance) { //{}里面是方法体
        System.out.println("账户" + accountNumber + "的余额" + balance + "元");
    }
}
public class 作业2 {
    static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.accountNumber = "123456";
        account.balance = -500;
        account.broadcast(account.accountNumber,account.balance);
    }

}


