

public class Task1 {
    public static int area(int length, int width) {
        return length * width;
    }

    public static double area(double length, double width) {
        return length * width;
    }
    public static void main(String[] args) {
        
        int result1 = area(5, 4);
        double result2 = area(5.5, 4.2);

        System.out.println("Integer area: " + result1);
        System.out.println("Double area: " + result2);

    }
}