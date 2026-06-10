import java.util.*;

public class part1{
void sort(int arr[]){
    int n = arr.length;
    for(int i = 0; i < n -1; i++){
        int minposition = i;
        for(int j = i + 1; j <n; j++){
            if(arr[j] < arr[minposition]){
                minposition = j;
            }
        }
        int t = arr[minposition];
        arr[minposition] = arr[i];
        arr[i] = t;
    }
}

public static void main(String[] args) {
      Scanner S = new Scanner(System.in);
      System.out.println("Enter the size of the area");
      int s = S.nextInt();
      int[]arr = new int[s];
      for(int i = 0; i < s; i++){
        System.out.println("Please enter the elements in the array");
        int n = S.nextInt();
        arr[i] = n;
      }
         int n = arr.length;
        part1 object = new part1();
        object.sort(arr);
        System.out.println("Sorted araay is ");
        for(int j = 0; j < n; j++){
            System.out.print(arr[j] + " ");
        }
        System.out.println("");
        S.close();
      }

}
