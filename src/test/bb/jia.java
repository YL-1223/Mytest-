package test.bb;

public class jia {
    public static void main(String[] args) {
        int a =1;
        ++a;
        System.out.println("a=" +a);
        int b =2;
        b++;
        System.out.println("b =" +b);
        int c =10;
        int d =c++;
        int e =++c;
        System.out.println("d=" +d);
        System.out.println("e=" +e);
        float n =12;
        System.out.println("面包成本价" + n);
        n = n + 9;
        int jk = 12;
        jk++; //  经实验证明，jk++ 为 jk + 1
        System.out.println("jk=" + jk);
        ++jk; //  经实验证明，++jk 为 jk + 1
        System.out.println("jk=" + jk);
        System.out.println("n=" +n);
        float bloof = 12;
        System.out.println("面包售价" + n);
        System.out.println("折扣价" + bloof);
        int bb =3;//去掉变量 int bbb =bb++;
//      int bbb =bb++;经实验证明，bb++ 和 ++bb 加的值都一样，"++"经证明，在前后都没区别，表达值+1
        int bbbb =++bb;
        System.out.println(bbbb);
        System.out.println("bbbb" + bbbb);

    }
}
