public class Recur2 {
    public static void main(String[] args){
        //int n=4;
        //towerOfHanoi(n, "A", "B", "C");
        //String sentence = "This Is Hawk";
        //int size = sentence.length()-1;
        //revString(sentence, size);
//        System.out.println();
        int[] arr = {1,2,4,5,6};
        System.out.println(isSorted(arr, 0));
    }

    public static boolean isSorted(int[] arr, int idx){
        if(idx == arr.length - 1){
            return true;
        }
        if (arr[idx] >= arr[idx + 1]) {
            return false;
        }
        return isSorted(arr, idx+1);
    }


    public static void revString(String str, int idx){
        if(idx == 1){
            System.out.println(str.charAt(idx));
            return;
        }
        System.out.print(str.charAt(idx));
        revString(str, idx-1);
    }

    

    public static void towerOfHanoi(int n, String source, String Helper, String Destination){
        if(n == 1){
            System.out.println("transfer disk " + n + " from " + source + " to " + Destination);
            return;
        }

        //transfer top n-1 from src to helper using dest as 'helper'
        towerOfHanoi(n-1, source, Destination, Helper);

        //transfer nth from src to dest
        System.out.println("Transfer disk " + n + " from " + source + " to " + Helper);

        //transfer n-1 from helper to dest using src as 'helper'
        towerOfHanoi(n-1,  Helper, source, Destination);
    }
}
