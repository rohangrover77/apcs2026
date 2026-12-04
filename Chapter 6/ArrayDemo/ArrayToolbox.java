/**
 * Write a description of class ArrayToolbox here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayToolbox
{
    //helper method to display array contents
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    //add bonus to every element of grades , capping any score at 100
    public static void curveScores(int[] grades, int bonus) {
        for (int i = 0; i < grades.length; i++) {
            grades[i] += bonus;
            if (grades[i] > 100) {
                grades[i] = 100;
            }
        }
    }
    
    //works on any array (sorted or unsorted)
    //worst case - O(n) - linear time - inspect all elements
    public static int linearSeach(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                //immediately exit upon first match
                return i;
            }
        }
        //target was not found
        return -1;
    }
    
    //precondition: arr must be sorted in ascending order
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        
        while (low <= high) {
            int middle = (low + high) / 2;
            
            if (arr[middle] == target) {
                return middle;
            }
            else if (target < arr[middle]) {
                high = middle - 1;
            }
            else {
                low = middle + 1;
            }
        }
        return -1;
    }
}

