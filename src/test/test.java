package test;

public class test {
    public static void main(String[] args) {
        int x = 12;
        {
            int Y = 96;

            System.out.println("x=" + x);
            System.out.println("y=" + Y);
            x=Y;
        }
        System.out.println("x="+ (x + 10));
    }

}
