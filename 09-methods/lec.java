

public class lec {
    void main(){
        printDivider();
        IO.println("Java Study Guide");  
        printDivider(); 
        main1(); 
        main2();

        printStudent("Alice", 20);

        double area = rectangleArea(5.0, 2.5);
        IO.println("Area: " + area);
        IO.println("Two rectangles: " + (area * 2));

        int value = 0;
        if (isEven(value)) {
            IO.println("Even");
        } else {
            IO.println("Odd");
        }

        IO.println(larger(8, 3));
        IO.println(larger(2, 7));
        IO.println(larger(5, 5));

        printPositive(-2);
        printPositive(5);
        IO.println("Main continues.");

        main4();
    }

    public static void printDivider() {
        IO.println("=======================");
    }


    //public means an access modifier, which means that the method can be called from outside the class.
    //static means that the method belongs to the class, rather than an instance of the class.
    //void means that the method does not return any value.
    //printDivider is the name of the method.
    //() means that the method does not take any parameters.
    
    public static int test() {
        return 5;  // This line will cause a compilation error because the method is declared as void and cannot return a value.
    }


    void main1(){
        IO.println("Start");
        showCard();
        IO.println("End");
    }

    public static void showCard() {
        printBorder();
        IO.println("Student");
        printBorder();
    }

    public static void printBorder() {
        IO.println("**********");
    }

    public static void main2(){
        greet("Mina", 3);
        greet("John", 5);
    }

    public static void greet(String name, int visits) {
        IO.println("Hello " + name + ", you have visited " + visits + " times.");
    }

    public static void printStudent(String name, int age){
        IO.println(name + " is " + age + " years old.");
    }

    public static double rectangleArea(double width, double height){
        return width * height;
    }

    public static boolean isEven(int number){
        return number % 2 == 0;
    }

    public static int larger(int a, int b){
        if (a >= b) {
            return a;
        } 
        return b;      
    }


    public static void printPositive(int number){
        if (number <= 0) {
            return;
        }
        IO.println("Positive: " + number);
    }

    //continue; is used to skip the current iteration of a loop and move on to the next iteration. It is typically used within loops (for, while, do-while) to skip certain iterations based on a condition.
    //break; is used to exit a loop or switch statement prematurely. When encountered, it immediately terminates the loop or switch and transfers control to the next statement after the loop or switch.
    //return value; is used to exit a method and optionally return a value to the caller. It is used in methods that have a return type other than void. When encountered, it terminates the method and returns the specified value to the caller.

    //local scope
    void main3(){
        int x = 10; // x is only accessible within this main method
        IO.println(x);
    }

    void main4(){
        int value = 10;
        IO.println("Before" + value);
        addOne(value);
        IO.println("After" + value);
    }

    public static void addOne(int number){
        number++;
        IO.println("Inside: " + number);
    }


    //Same name, different parameter list: OVERLOADING
    void main5(){
        IO.println(add(2, 3));
        IO.println(add(2.5, 3.0));
    }

    public static int add(int a, int b){
        return a + b;
    }

    public static double add(double a, double b){
        return a + b;
    }


}
