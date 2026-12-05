public class schoolstuff {
    public static void main(String[] args) {
        int a = 2;
    int b = 5;
    int c = 4;
    int d = 7;

    b *= 2;  //10
    a += d;  //9
    c /= a;  ////0
    d %= b;  //7

    System.out.println(b - a * c + d);
    System.out.println(a);
    System.out.println(b);
    System.out.println(c);
    System.out.println(d);
    }
}
