package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // 이곳에 코드를 작성하세요.

        int menuNumber=0;
        String menuName = null;
        int count = 0;
        int result = 0;
        int amePrice = 3000;
        int cafePrice = 3500;
        int banilaPrice = 4000;

        while (true){
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력 : ");
            menuNumber = scanner.nextInt();
            if(menuNumber == 0){
                break;
            } else if(menuNumber>3||menuNumber<0) {
                System.out.println("잘못된 메뉴 번호입니다.");
                continue;

            }
            menuName = switch (menuNumber){
                case 1 -> "아메리카노";
                case 2 -> "카페라떼";
                case 3 -> "바닐라라떼";
                default -> null;

            };

            System.out.print("개수 입력 : ");
            count = scanner.nextInt();
            if(count <1){
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            if(menuNumber == 1){
                result += (amePrice*count);
            }
            else if(menuNumber == 2){
                result += (cafePrice*count);
            }
            else if(menuNumber == 3){
                result += (banilaPrice*count);
            }

        }

        double discountRate = 10;
        double discountPrice = 0;
        double allResult = 0;


        if (result >= 15000){
            allResult = result * (1-(discountRate/100));
            discountPrice = result *(discountRate/100.0);
        }
        else {
            allResult = result;
            discountPrice = 0;
        }

        System.out.println("총 결제 금액 : " + result);
        System.out.println("할인 금액 : " + (int)(discountPrice));
        System.out.println("최종 금액 : " + (int)allResult);


    }
}

/*
에헤이 ㅋㅋ 오늘따라 구멍이 왜이렇게 많냐 ㅋㅋㅋ
아무튼 일단 다 했고
일단 커밋 해도 돼?
 */