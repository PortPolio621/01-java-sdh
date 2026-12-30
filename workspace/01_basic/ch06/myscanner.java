package ch06;
import java.util.Scanner;

public class myscanner {

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.print("학생 수를 입력하세요 : ");
        int count = input.nextInt();
        String[] names = new String[count];
        int[] scores = new int[count];

        int result = 0;

        for (int i = 0; i < count; i++) {
            System.out.print((i+1)+"번째 학생 이름 : ");
            names[i] = input.next();


            System.out.print((i+1)+"번쨰 학생 점수 : ");
            scores[i] = input.nextInt();
            result += scores[i];

        }


        double average = result / (double)count;

        for (int i = 0; i < count; i++) {
            System.out.println(names[i] + " : " + scores[i]);
        }
        System.out.println("총점 : " + result);
        System.out.println("평균 : " + average);

        int min = scores[0];
        int max = scores[0];
        int minNumber = 0;
        int maxNumber = 0;

        for (int i = 0;  i < count; i++) {
            if(min>scores[i]){
                min = scores[i];
                minNumber = i;
            }

            if(max<scores[i]){
                max = scores[i];
                maxNumber = i;

            }
        }

        System.out.println("최고점을 받은 학생의 이름 : " + names[maxNumber]);
        System.out.println("점수 : " + max);

        System.out.println("최저점을 받은 학생의 이름 : " + names[minNumber]);
        System.out.println("점수 : " + min);








    }

}
/*
    추가 도전인데 어렵다... 풀긴 풀었어
    추가적으로 필요한 변수가 많았고 그랬는데 활용은 했어
    근데 궁금한 게, 마지막쯤에 maxNumber,max 구하는 거 있잖아?
    거기에 else를 붙여버리니까 이름 쪽에서는 최고점이랑 저점이 같은 사람이 뜨던데
    이건 비교 간 else가 발동되서 그런거야?
    궁금해
 */