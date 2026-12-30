package ch08;

public class ForQuiz {
    static void main() {
        // 1~100까지의 합계를 구하는 코드 작성
        // 1~100까지 중 홀수 합계
        // 1~100까지 짝수 합계

        int result = 0;
        int isOdd = 0;
        int notOdd = 0;
        for (int i = 1; i <= 100; i++) {
            result += i;

        }

        for (int i = 1; i <= 100; i++) {
            if(i%2==0){
                notOdd += i;
            }
            else {
                isOdd += i;
            }
        }

        System.out.println("=== 계산 결과 ===");
        System.out.println("전체 합계 : " + result);
        System.out.println("짝수 합계 : " + notOdd);
        System.out.println("홀수 합계 : " + isOdd);
    }
}
