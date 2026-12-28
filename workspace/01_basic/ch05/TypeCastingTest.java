package ch05;

public class TypeCastingTest {
    static void main() {
        int a = 2100000000;
        double b = a; // a에 double 붙이면 명시적 형변환, 강제 형변환, 근데 지금 상황에선 필요 없음

        System.out.println(a + "->" + b);

        double pi = 3.14;
        int p = (int) pi; // 이 때 pi 앞에 아무것도 안 붙이고 있다면 컴파일 문제 발생, 데이터 손실 발생가능
        // 상관없다면 pi 앞에 int를 붙여 명시적 형변환 진행, 다만 소수점 표현 불가능
    }
}
