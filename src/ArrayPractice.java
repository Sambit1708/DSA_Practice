public class ArrayPractice {

    public int[] arrOfZero;

    public int[] array;

    public int[] arrayOfMissing;

    public ArrayPractice() {
        arrOfZero = new int[]{1,2,0,4,5,0,7,8,0,0};
        array = new int[]{5, 1, 4, 3, 2, 0};
        arrayOfMissing = new int[]{1,3};
    }

    public void printArray(int[] arr) {
        System.out.print("Array: [ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if(i != arr.length-1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }

    public void reverseArr(int[] arr, int i, int j) {
        while(i <= j) {
            int temp = arr[i];
            arr[i++] = arr[j];
            arr[j--] = temp;
        }
    }

    public void leftRotate(int k) {
        int n = arrOfZero.length;
        k = k % n;
        reverseArr(arrOfZero, 0, k - 1);
        reverseArr(arrOfZero, k, n-1);
        reverseArr(arrOfZero, 0, n-1);
    }

    public void moveZeroToRight() {
        int ptr1 = 0, ptr2 = 0;
        while(ptr1 < arrOfZero.length && ptr2 < arrOfZero.length) {
            if(arrOfZero[ptr2] != 0 && arrOfZero[ptr1] == 0) {
                int temp = arrOfZero[ptr2];
                arrOfZero[ptr2] = arrOfZero[ptr1];
                arrOfZero[ptr1] = temp;
            }
            if(arrOfZero[ptr2] == 0) {
                ptr1 = ptr2;
            }
            ptr2++;
        }
    }

    public void findSecondLargestWithoutSort(int[] arr) {
        int k = 3;
        int maxEle = Integer.MAX_VALUE;

        while (k-- > 0) {
            int nextToMaxEle = Integer.MIN_VALUE;
            for(int a : arr) {
                if(a < maxEle && a >= nextToMaxEle) {
                    nextToMaxEle = a;
                }
            }
            maxEle = nextToMaxEle;
        }

        System.out.println(maxEle);
    }

    public void checkIfArrayIsSorted(int[] arr) {
        int temp = arr[0];
        for(int i=1; i<arr.length; i++) {
            if(arr[i] < temp) {
                System.out.println(arr[i] + " is not sorted");
                break;
            }
            temp = arr[i];
        }

        System.out.println("Array is sorted");
    }

    public void missingNumberInAnArray(int[] arr) {
        int n = arr.length;

        int maxEle = arr[0];
        for(int a : arr) {
            maxEle = Math.max(maxEle, a);
        }

        int[] arr1 = new int[maxEle+1];
        for(int i = 0; i < n; i++) {
            arr1[arr[i]] = 1;
        }

        for(int i = 1; i < arr1.length; i++) {
            if(arr1[i] == 0) {
                System.out.println(i + " is not found");
            }
        }
    }
}
