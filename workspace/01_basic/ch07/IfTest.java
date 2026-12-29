package ch07;

public class IfTest {
    static void main() {
        // 입력한 숫자가 3의 배수일 경우, "3의 배수입니다" 출력
        // 3의 배수가 아닌 경우, 홀수나 짝수 여부를 출력한다.

        int number = 17;

        if(number % 3 == 0)
        {
            System.out.println(number + "은 3의 배수가 맞습니다.");
        }
        else if (number % 2 == 0)
        {
            System.out.println(number + "은 짝수입니다.");
        }
        else {
            System.out.println(number + "은 홀수입니다.");
        }
    }
}
