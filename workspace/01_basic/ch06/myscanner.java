package ch06;
import java.util.Arrays;
import java.util.Scanner;

public class myscanner {
    static void main() {
        Scanner input = new Scanner(System.in);

        System.out.print("상품 개수를 입력하세요 : ");
        int count = input.nextInt();
        String[] productName = new String[count];
        int[] price = new int[count];
        int[] productCount = new int[count];
        int result1 = 0;
        int result2 = 0;
        double discount = 10.0;
        double dcPrice = 0;
        int[] productPrice = new int[count];

        int i =0;


        if(count>=1)
        {
            do{
                System.out.print((i+1) + "번째 상품명 : ");
                productName[i] = input.next();

                System.out.print("가격 : ");
                price[i] = input.nextInt();

                System.out.print("개수 : ");
                productCount[i] = input.nextInt();

                result1 += price[i]*productCount[i];

                productPrice[i] +=price[i]*productCount[i];


                i++;

            }while(i<count);
        }

        int maxPrice = price[0];
        int minPrice = price[0];

        String minProduct = productName[0];
        String maxProduct = productName[0];


        for (int j = 0; j < count; j++) {
            if (maxPrice<price[j]){
                maxPrice = price[j];
                maxProduct = productName[j];
            }

            if(minPrice>price[j]){
                minPrice = price[j];
                minProduct = productName[j];
            }
        }


        if(result1>=50000){
            result2 += result1*(1-(discount/100.0));
            dcPrice = result1 * (discount/100);
        }
        else {
            result2 += result1;
        }

        System.out.println("총 상품 금액 : " + result1);
        System.out.println("할인 금액 : " + (int)dcPrice);
        System.out.println("최종 결재금액 : " + result2);

        System.out.println("가장 비싼 상품 : " + maxProduct);
        System.out.println("비싼 상품 가격(단일) : " + maxPrice);

        System.out.println("가장 저렴한 상품 : " + minProduct);
        System.out.println("저렴한 상품의 가격 : " + minPrice);

    }
}
/*
    15번 문제 기본 문제와 추가도전 하나만(할인 금액 0인 경우) 일단 보내고
    나머지 두 개는 앞에 문제 보고 이미 거의 다 짜버리는 바람에 ㅋㅋ 새로
    배열로 만들어서 따로 보내줄께

    필요했던 별도의 그릇이 코드 짤 때마다 계속 떠오르고 해서 약간 햇갈리긴 했는데 ㅋㅋ
    아무튼 그것들을 다 이용했고
    그리고, 꼭 할인율이든, 할인된 금액을 적든, 중요한 거는 왠만해선 곱셈으로 그 비율을
    곱해줘야 한다는 점인 거 같아.
    그리고 기본적으로 do while을 써서, 전역 변수 선에서 입력을 편하게 받을 수 있게 했어.
    또, 마지막에 5만원 이상 이하일 때 else가 필요 없는 줄 알았는데 ㅋㅋ
    할인율이 0이 되는 건 그렇다 쳐도 최종 결재 금액이 0이 되길래 ㅋㅋ
    급하게 else 넣고 최종 결재금액을 총 상품 금액에 더하는 식(사실 대입해도 되는데)
    으로 처리했어
 */