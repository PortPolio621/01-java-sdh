package ch05;

import java.util.Scanner;

// 완성본은 ch05.ScannerSolve.java로 작성하세요.
public class ScannerSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner scanner = new Scanner(System.in);

        IO.print("이름을 입력해주세요 : ");
        String name = scanner.nextLine();

        IO.print("국어 점수를 입력해주세요 : ");
        double koreanScore = scanner.nextInt();

        IO.print("영어 점수를 입력해주세요 : ");
        double englishScore = scanner.nextInt();

        IO.println("----- 입력 결과 -----");
        IO.println("이름 : " + name);
        System.out.println("총점 : " + (koreanScore+englishScore));
        IO.println("평균 점수 : " + (double) ((koreanScore+englishScore) / 2));

        scanner.close();

        // [문제 1] 사용자에게 이름(문자열), 국어 점수(정수), 영어 점수(정수)를 입력받아
        // 이름, 총점, 평균(소수 첫째 자리)을 출력하세요.
        // 힌트: nextLine(), nextInt(), System.out.printf()를 활용하세요.
        // 예상 출력 (입력 예: 하루, 90, 85):
        // 하루님의 총점: 175, 평균: 87.5

        // 이곳에 코드를 작성하세요.

        scanner.close();
    }
}

