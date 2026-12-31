package hw01;

import java.util.Scanner;

// [문제 2] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int answerNumber = (int) (Math.random() * 50) + 1;
        int inputNumber = 0;
        int count = 0;
        // 이곳에 코드를 작성하세요.

        while (true) {
            System.out.print("1~50 사이 숫자 입력: ");
            inputNumber = scanner.nextInt();

            if (inputNumber < 1 || inputNumber > 50) {
                System.out.println("1부터 50 사이의 숫자를 입력해 주세요.");
            } else if (answerNumber < inputNumber) {
                System.out.println("DOWN");
                count++;
            } else if (answerNumber > inputNumber)  {
                System.out.println("UP");
                count++;
            } else {
                count++;
                System.out.printf("정답입니다! %d번 만에 맞추셨습니다!", count);
                break;
            }

        }
    }
}
/*
어라 ㅋㅋㅋ printf 하면서 직접 타이핑을 한 부분만 차이가 발생했네 ㅋㅋㅋ
그래도 필수 수정사항 잘 챙겨서 다행이다
뭐 바로 알아서 커밋해도 되겠지만 ㅋㅋ 그래도 일단 보내고 커밋하려고 일단 보내고 ㅋㅋ
그래도 이번엔 문제를 잘 발견하고 수정 잘한 거 같아 ㅋㅋ
범위 판정을 3번째 else if에 걸쳤다가 ㅋㅋ 작동 안하는 걸 본 게 기억이 남아 ㅋㅋ
 그러고 실행하니까 0 치는데 UP 문구가 뜨더라고 ㅋㅋ 역시 테스트는 중요한 거 같아 ㅋㅋ
 */