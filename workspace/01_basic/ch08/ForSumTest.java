package ch08;

public class ForSumTest {
    static void main() {
        System.out.println("=== [문제 1] for 문으로 1~10 합계 구하기 ===");

        int sum = 0;

        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        System.out.println("1~10까지의 합 : " + sum);
    }
}
