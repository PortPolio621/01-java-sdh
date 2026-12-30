package ch08;

// 처음에 1원 받고 이후 1억까지 가려면
// 몇 달이 지나야 할까?
public class WhileSalaryTest {

    static void main() {
        int month = 1;
        int salary = 1;


        while(salary<= 100_000_000){
            System.out.println(month + "달차 월급 : " + salary);
            salary *= 2;
            month++;

        }
        System.out.println(month + "달만에 월급이 " + salary + "원이 되었습니다.");



    }
}
