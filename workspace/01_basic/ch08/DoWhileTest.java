package ch08;
// 카페 메뉴 주문

import java.util.Scanner;

public class DoWhileTest {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int menu;

        do{
            System.out.println("=== 메뉴 ===");
            System.out.println("1. 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            System.out.print("메뉴를 골라주세요. ");
            menu = scanner.nextInt();

            switch (menu){
                case 1 -> System.out.println("아메리카노");
                case 2 -> System.out.println("카페라떼");
                case 0 -> System.out.println("종료합니다.");
                default -> System.out.println("잘못된 메뉴를 입력했습니다. 다시 선택해주세요");
            }

            System.out.println();

        }while(menu != 0);


    }
}
