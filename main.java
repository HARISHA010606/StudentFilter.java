import java.util.Scanner;
public class main{
    public static boolean prime (int a) {
        if (a <= 1) {
            return true;
        }
        for (int i = 2; i <= a / 2; i++) {
            if (a % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int arr[] = new int[a];
        for (int i = 0; i < a; i++) {
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<a;i++){
            if(prime (arr[i])){
                System.out.println(arr[i]);
            }
        }
    }
}