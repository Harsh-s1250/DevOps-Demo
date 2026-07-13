public class LinearSearch {

    public static void main(String[] args) {

        int[] arr = {10, 25, 15, 40, 50};
        int key = 15;
        int index = -1;

        // Linear Search
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                index = i;
                break;
            }
        }

        if (index != -1)
            System.out.println("Element found at index " + index);
        else
            System.out.println("Element not found");
    }
}