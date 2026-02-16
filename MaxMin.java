package Test3;
import java.util.Scanner;

public class MaxMin {
    public static void findMinMax(int[]numbers){
        if(numbers==null || numbers.length==0){
            System.out.println("Error:Invalid Array");
        }
        int min=numbers[0];
        int max=numbers[0];
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]<min){
                min=numbers[i];
            }
            if(numbers[i]>max){
                max=numbers[i];
            }
        }System.out.println("Min:"+min+","+"Max:"+max);
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int array1[]={7,2,9,1,5};
        int array2[]={-10,0,50,-2};
        int array3[]={5,5,5};
        int array4[]={};



        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int userArray[] = new int[n];

        System.out.println("Enter elements:");
        for(int i = 0; i < n; i++){
            userArray[i] = sc.nextInt();
        }

        findMinMax(userArray);
        findMinMax(array1);
        findMinMax(array2);
        findMinMax(array3);
        findMinMax(array4);
    }
}
