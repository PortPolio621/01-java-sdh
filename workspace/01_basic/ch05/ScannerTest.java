package ch05;
import java.util.Scanner;

public class ScannerTest {
    static void main() {
        Scanner scans = new Scanner(System.in);

        System.out.print("이름 입력 : ");
        String name = scans.nextLine(); // 통째로 한 줄을 읽어라 (문자열 읽기)

        System.out.print("나이 입력 : ");
        int age = scans.nextInt(); // 정수 읽기

        System.out.print("키 입력 : ");
        int height = scans.nextInt();

        System.out.printf("입력 결과 - 이름 : %s, 나이 : %d, 키 : %d", name, age, height);
    }
}
