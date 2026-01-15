//public class BinarySearch_IterativeRecursive {
//    public static void main(String[] args) {
//        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45, 56};
//        int target = 23;
//
//        int index = binarySearchIterative(arr, target);
//        if(index != -1) {
//            System.out.println("Element " + target + " found at index " + index);
//        }else {
//            System.out.println("Element " + target + " not found");
//        }
//        }
//
//    public static int binarySearchIterative(int[] arr, int target) {
//
//        int low = 0, high = arr.length - 1;
//        while(low <= high) {
//
//            int mid = (low + high) / 2;
//
//            if(arr[mid] == target){
//                return mid;
//            }
//            else if(target > arr[mid]) {
//                low = mid + 1;
//            }
//            else {
//                high = mid - 1;
//            }
//        }
//        return -1;
//    }
//}

public class BinarySearch_IterativeRecursive {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 50, 60};
        int target = 50;
        int index = binarySearchRecursive(arr,0, arr.length-1,target);
        if(index != -1) {
            System.out.println("Element " + target + " found at index " + index);
        }else {
            System.out.println("Element " + target + " not found");
        }
    }
    public static int binarySearchRecursive(int[] arr, int low, int high, int target) {

        if(low > high) {
            return -1;
        }
        int mid = (low + high) / 2;
        if(arr[mid] == target){
            return mid;
        }
        if(target < arr[mid]) {
            return binarySearchRecursive(arr, low, mid - 1, target);
        }
        return binarySearchRecursive(arr, mid + 1, high, target);
    }
}
