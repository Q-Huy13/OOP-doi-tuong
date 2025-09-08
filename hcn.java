import java.util.Scanner;
class Rectangle {
    private int x; 
    private int y; 
    public Rectangle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getArea() {
        return x * y;
    }
    public int getPerimeter() {
        return 2 * (x + y);
    }
}
public class hcn {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x <= 0 || y <= 0) {
            System.out.println("Không thỏa mãn!");
        } else {
            Rectangle rect = new Rectangle(x, y);
            System.out.println("Dien tích = " + rect.getArea());
            System.out.println("Chu vi = " + rect.getPerimeter());
        }
        sc.close();
    }
}
