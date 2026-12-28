package ch05;

public class PrimitiveTypeTest {
    static void main() { // 메인 매서드, 코드의 시작과 끝이다.
        int age; // 변수 선언
        age = 25; // 변수의 값을 할당한다, 이제 age는 25의 값을 가짐.
        IO.println(age);
        age = 30; // 변수에 값을 새로운 값으로 재할당
        IO.println(age);

        int score = 100; // 변수 선언과 동시에 값을 할당. score에 100 할당
        System.out.println(score);

        byte b = 127;
        IO.println(b);

        short a = 10000;
        System.out.println(a);

        int num = 1000000000;
        IO.println(num);

        long bigNum = 10000000000L;
        IO.println(bigNum);

        double py = 3.1415926535;
        IO.println(py);
        // 반지름의 길이가 5인 원의 넓이를 계산해서 출력
        IO.println(4*4*py);

        float shortpy = 3.14F;
        IO.println(shortpy);

        boolean isGood = true;
        System.out.println(!isGood);

        boolean isMan = true;
        System.out.println(isMan);

        char grade = 'A';
        IO.println(grade);

        // 문자열 : 2글자 이상 문자들을 저장하고 싶을 떄 사용
        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        IO.println(firstName +" "+ lastName);

        final double PI = 3.1415926535;
        IO.println(PI*5*5);

    }


}
