public class LinearSearch_IterativeRecursive {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 12};
        int index = linearSearch_Iterative(arr, 6);

        System.out.println(index == -1 ? "Not Found" : "Found at index: " + index);
    }
    public static int linearSearch_Iterative(int[] arr, int search) {

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == search) {
                return i;
            }
        }
        return -1;
    }
}

//Recursive
//public class LinearSearch_IterativeRecursive {
//
//    // Recursive function
//    public static int linearSearchRec(int[] arr, int search, int index) {
//
//        if(index == arr.length) {
//            return -1;
//        }
//
//        if(arr[index] == search) {
//            return index;
//        }
//        return linearSearchRec(arr, search, index + 1);
//    }
//
//    // Main function
//    public static void main(String[] args) {
//
//        int[] arr = {2, 4, 6, 8, 12};
//        int search = 12;
//
//        int result = linearSearchRec(arr, search, 0);
//
//        if(result == -1)
//            System.out.println("Element not found");
//        else
//            System.out.println("Found at index: " + result);
//    }
//}