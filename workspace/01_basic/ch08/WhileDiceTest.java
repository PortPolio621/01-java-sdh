package ch08;

// 6이 나올 때까지 주사위를 던져보자
public class WhileDiceTest {
    static void main() {
        int targetNumber = 0;
        int count = 0; // 던진 횟수

        while(targetNumber != 6) { // 주사위가 6이 될 때까지 던져라
            // 주사위 던지기
            targetNumber = (int)(Math.random()*6)+1;
            count++;
            System.out.println(count +"번째 주사위 값 : " +targetNumber);


        }
    }
}
