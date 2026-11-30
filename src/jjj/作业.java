package jjj;

class Staff {
    String name;
    int a1;
}
public class 作业 {
//    传递基本类型的参数，进行加薪操作
    public static void modifySalary(int a1){
        a1 += 1000;
    }
//    传递Staff对象类型操作，进行加薪操作
    public static void modifySalary(Staff staff){
        staff.a1 += 1000;
    }

    static void main(String[] args) {
        Staff staff = new Staff();
        staff.name = "NPC";
        staff.a1 = 5000;

        System.out.println("原本薪水:" + staff.a1 + "元/月");
        modifySalary(staff.a1);

        System.out.println("值递加薪" + staff.name + "加薪后薪水为" + staff.a1 + "元/月");
        modifySalary(staff);

        System.out.println("引用传递加薪:" + staff.name + "加薪后薪水为" + staff.a1 + "元/月");
    }
}
