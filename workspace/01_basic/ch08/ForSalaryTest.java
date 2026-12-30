package ch08;

public class ForSalaryTest {

    // 첫 달 1원, 매달 2배씩 늘 때,
    // 3년째 되는 날엔 얼마를 받나
    static void main() {

        long salary = 1L;
        int month;
        for (month = 1; month < 36; month++) {
            salary *= 2;
        }
        System.out.println(month + "개월 째 되는 날의 월급 : " + salary);
    }
}
