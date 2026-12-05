public class AverageReport {
    void main(){
        double mean = average(80.0, 91.0);
        printAverage("Ada", mean);
    }
    public static double average(double first, double second){
        return (first + second) / 2.0;
    }

    public static void printAverage(String name, double mean){
        IO.println(String.format("%s: %.1f%n", name, mean));
    }
}
