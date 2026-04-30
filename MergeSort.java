import java.util.Arrays;
public class MergeSort {
    public static void main(String[] args){
        int[] arr = {2,5,1,2,8,6,0,11,53,23,12};
        mergeSort(arr);

        System.out.println(Arrays.toString(arr));

    //    for(int num: arr){
    //        System.out.print(num + " ");
    //    }
    }

    public static void mergeSort(int[] arr){
        if(arr == null || arr.length <= 1){
            return;
        }

        int mid = arr.length/2;
        int[] left = new int[mid];
        int[] right= new int[arr.length - mid];

        //Fill the temp subarrays
        for(int i=0; i<mid; i++){
            left[i] = arr[i];
        }
        for(int i=mid; i<arr.length; i++){
            right[i-mid] = arr[i];
        }

        mergeSort(left);
        mergeSort(right);

        merge(arr, left, right);
    }

    public static void merge(int[] arr, int[] left, int[] right){
        int i=0, j=0, k=0;

        while(i<left.length && j<right.length){
            if(left[i] <= right[j]){
                arr[k] = left[i];
                i++;
            }
            else{
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        while(i<left.length){
            arr[k++] = left[i++];
        }
        while(j<right.length){
            arr[k++] = right[j++];
        }
    }
}
