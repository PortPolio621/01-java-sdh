package ch07;

public class SwitchSolve {
    static void main() {
        // role이 ADMIN일 경우 관리자 권한 출력, 유저일 경우 일반 사용자 출력
        // 둘 다 아닐 경우 권한 없음
        String role = "USER"; // 관리자와 유저 중 하나가 온다.
        /*
        switch (role){
            case "ADMIN":
                System.out.println("관리자 권한");
                break;
            case "USER":
                System.out.println("일반 사용자");
                break;
            default:
                System.out.println("권한 없음");
                break;
        }
         */

        // Switch Expression으로 구현.
        switch (role){
            case "ADMIN" -> System.out.println("관리자 권한");
            case "USER" -> System.out.println("일반 사용자");
            default -> System.out.println("권한 없음");

        }


        // 일요일이랑 토요일일 경우 주말, 아닐 경우 평일
        // 요일이 아닐 경우 알 수 없음을 출력
        String day = "MON"; // 일 월 화 수 목 금 토
/*
        switch (day){
            case "MON":
            case "TUE":
            case "WED":
            case "THR":
            case "FRI":
                System.out.println("평일입니다.");
                break;
            case "SAT":
            case "SUN":
                System.out.println("주말입니다");
                break;
            default:
                System.out.println("알 수 없습니다");
                break;
        }
*/

        // switch Expression으로 구현

        switch (day) {
            case "SUN", "SAT" -> System.out.println("주말");
            case "MON", "TUE", "WEN", "THR", "FRI" -> System.out.println("평일");
            default -> System.out.println("알 수 없습니다.");
        }


        // 1이면 하나, 2면 둘 출력
        // 나머지는 기타 출력
        int number = 1; // 1 또는 2


        /*switch (number)
        {
            case 1:
                result = "하나";
                break;
            case 2:
                result = "둘";
                break;
            default:
                result = "기타";
                break;
        }*/

        String result = switch (number){
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };


        System.out.println(result);
    }
}
