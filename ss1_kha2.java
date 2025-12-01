import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số thứ nhất: ");
        int firstNumber = scanner.nextInt();
        System.out.print("Nhập số thứ hai: ");
        int secondNumber = scanner.nextInt();

        System.out.println("--- Kết quả ---");
        System.out.println("FirstNumber = " + firstNumber);
        System.out.println("SecondNumber = " + secondNumber);
        //Tính tổng
        int sum = firstNumber + secondNumber;
        System.out.println("Tổng = " + sum);

        //Tính hiệu
        int hieu = firstNumber - secondNumber;
        System.out.println("Hiệu = " + hieu);

        //Tính tích
        int tich = firstNumber * secondNumber;
        System.out.println("Tích = " + tich);

        //Tính thương
        int thuong = firstNumber / secondNumber;
        System.out.println("Thương = " + thuong);

        //Tính phần dư
        int phandu = firstNumber % secondNumber;
        System.out.println("Phần dư = " + phandu);
    }
}