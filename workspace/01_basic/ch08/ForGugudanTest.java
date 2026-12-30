package ch08;
// 구구단 출력
public class ForGugudanTest {

    static void main(String[] args) {
        int dan = Integer.parseInt(args[0]);

        for (int i = 1; i <= 9; i++) {
            System.out.printf("%d x %d = %d\n", dan, i, dan*i);
        }
    }
}
