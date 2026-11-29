import java.util.*;
public class insertionSort {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size: ");
        int size = sc.nextInt();

        int array[] = new int[size];
        System.out.println("enter array: ");

        for(int i = 0; i < size; i++){
            array[i] = sc.nextInt();
        }

        for(int i = 1; i < array.length; i++){
            int current = array[i];
            int j = i-1;
            while(j >= 0 && current < array[j]){
                array[j+1] = array[j];
                j--;
            }
            array[j+1] = current;            
        }

        for(int i = 0; i < array.length; i++){
            System.out.print(array[i]+" ");
        }

        sc.close();
    }
    
}
