package ch09;

public class ScoreTest {
    static void main() {
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namukor = 90;
        int namuEng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균
        int haruSum = haruKor + haruEng + haruMath;
        double haruAverage = haruSum / 3.0;
        System.out.println("하루의 총점 : " + haruSum);
        System.out.println("하루의 평균 : " + haruAverage);

        int namuSum = namukor + namuMath + namuEng;
        double namuAverage = namuSum / 3.0;
        System.out.println("나무의 총점 : " + namuSum);
        System.out.println("나무의 평균 : " + namuAverage);

        // 반 총점과 평균 출력

        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum / (3* 2.0);
        System.out.println("전체 총점 : " + totalSum);
        System.out.println("전체 평균 : " + totalAvg);

    }
}
