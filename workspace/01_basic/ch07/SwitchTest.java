package ch07;

public class SwitchTest {
    static void main() {
        int month = 12;

        switch (month){
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일입니다.");
                break;
            default:
                System.out.println(month + "월의 마지막 날은 31일입니다.");
                break;

        }

        // v02
        switch (month){
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println(month + "월의 마지막 날은 31일입니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println(month + "월의 마지막 날은 30일입니다.");
                break;
            case 2:
                System.out.println(month + "월의 마지막 날은 28일입니다.");
                break;

        }

    }
}
