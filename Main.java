import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println(SieveofEratosthenes(7));
        GoldbachConjecture(1100);

        ArrayList<Integer> a1 = new ArrayList<>(Arrays.asList(2, 3, 4, 5, 3, 2, 3, 4, 3, 2 ,3 ,4 ,4, 4, 4, 4 ,4, 4 ,4, 1, 2, 3));
        ArrayList<Integer> b1 = new ArrayList<>(Arrays.asList(4, 5, 6));
        System.out.println(BigInts(a1, b1));

    }

    public static ArrayList<Integer> SieveofEratosthenes (int n){

        ArrayList<Integer> ans = new ArrayList<>();

        boolean[] isPrime = new boolean[n+1];

        for (int i = 2; i <= n; i++) {
            isPrime[i] = true;
        }

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        for (int a = 2; a<=n; a++){

            if (isPrime[a]){
                ans.add(a);
            }

        }


        return ans;
    }

    public static void GoldbachConjecture(int n){

        ArrayList<Integer> list = new ArrayList<>();
        list = SieveofEratosthenes(n);
        int a = 0;
        int b = 0;
        for (int i = 0; i<list.size(); i++){
            for (int z = 0; z<list.size(); z++){
                if (list.get(i) + list.get(z) == n){
                    a = list.get(i);
                    b = list.get(z);
                }
            }
        }
        System.out.println(a + ", " + b);
    }

    public static ArrayList<Integer> BigInts(ArrayList<Integer> a, ArrayList<Integer> b) {
        ArrayList<Integer> result = new ArrayList<>();
        int carry = 0;

        int i = a.size() - 1;
        int j = b.size() - 1;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) {
                sum += a.get(i);
                i--;
            }

            if (j >= 0) {
                sum += b.get(j);
                j--;
            }

            result.add(0, sum % 10);
            carry = sum / 10;
        }

        return result;
    }


}