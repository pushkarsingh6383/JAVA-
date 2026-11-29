import java.util.*;
public class bubbleSort{
    public static void main(String[] asr){

        Scanner sc = new Scanner(System.in);
        System.out.print("enter size: ");
        int size = sc.nextInt();
        System.out.print("enter array: ");
        int array[] = new int[size];

        for(int i = 0; i < size; i++){
            array[i] = sc.nextInt();
        }

        for(int i = 0; i < size; i++){
            for(int j = 0; j < size-i-1; j++){
                if(array[j] > array[j+1]){
                    int temp = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temp;
                }
            }
        }
        for(int i = 0; i < size; i++){
            System.out.print(array[i]+" ");
        }
        sc.close();

    }
}