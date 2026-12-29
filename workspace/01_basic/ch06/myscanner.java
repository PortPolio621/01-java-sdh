package ch06;
import java.util.Scanner;

public class myscanner {


    static void main() {
       Scanner input = new Scanner(System.in);
        System.out.print("캐릭터 레벨을 입력하세요 : ");
        int level = input.nextInt();
        System.out.print("파티 인원을 입력하세요 : ");
        int personnel = input.nextInt();

        System.out.println("===== 입장 여부 검사 결과 =====");
        if(level>0&&personnel>0){
            if(level >= 100 && personnel >= 4){
                System.out.println("보스 입장 가능");
            }
            else if(level<100&&personnel<4){
                System.out.println("레벨과 파티인원이 모두 부족합니다.");
            }
            else if (level<100){
                System.out.println("레벨이 부족합니다.");
            }
            else{
                System.out.println("인원이 부족합니다.");
            }
        }
        else{
            System.out.println("잘못된 입력입니다 다시 입력하세요");
        }
    }
}
/*
자 9번 문제야
8번 문제에서 했던 고민을 바로 적용시킬 수 있는 문제가 바로 9번에서 나왔구나
여튼 그래서 둘 다 안되는 조건을 둘 다 되는 거 바로 뒤에 붙였고.
중요한 건 중첩 if문 형태를 띄는 게 맞다 생각했어.
바로 음수 처리를 위해서지, 그리고 레벨과 인원 둘 다 양수여야 조건 검사에 의미가 있다 생각해서
맨 바깥쪽 if에는 &&를 사용했어

 */