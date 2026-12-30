package ch08;


// 1 ~ 5까지 합계를 구하는 예제
public class WhileTest {
    static void main() {

        int number = 5;
        int i = 1;
        int result = 0;

        while(i<=number){
            result += i;
            System.out.println("i : " + i + " result : " + result);
            i++;
        }
        System.out.println("1부터 " + number + "까지의 합계 : " + result);
    }

    public static class ForGugudanTest {
        static void main() {

        }
    }
}
