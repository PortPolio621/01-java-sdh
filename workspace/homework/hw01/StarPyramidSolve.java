package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int floor;


        do{
            System.out.print("피라미드 층수 입력 (1~10): ");
            floor = scanner.nextInt();
            if(floor<1||floor>10){
                System.out.println("1~10 사이의 숫자를 입력해 주세요.");
                continue;
            }

            for (int i = 1; i <= floor; i++) {
                for (int k = floor - i; k > 0; k--) {
                    System.out.print(" ");

                }
                for (int j = 1; j <= 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();

            }


            break;





        }while(true);

    }
}
/*
좋아 수정했어
앞에 공백에 대한 정확한 구조는. 5층일 때 4 3 2 1 0 이런 개수로 공백이 출력되는데
실제 반복 횟수는 4번만 해도 된다는 걸 잊었네 ㅋㅋ 그러니까 자꾸 4 3 2 1 0하는 바람에
자연스럽게 5번 동일한 줄 알았는데 그게 아니였구나,
그리고 일단 else 삭제했어
단계 단계 테스트하면서 했는데 그러다가 어디서 무한반복을 한 번 겪었는데
거기서 내가 else를 넣자는 판단을 한 거 같아.
뭔가 별 출력 구조는 잘 잡았는데, 공백에 대한 구조를 잘못 잡은 게 컸다 ㅋㅋ
뭔가 한 번 문제와 출력 결과를 보고 한 번 분석해서 필요 인자나 구조 분석을 해서 적어보는 것도 좋을 거 같다는 생각이 드네
 */