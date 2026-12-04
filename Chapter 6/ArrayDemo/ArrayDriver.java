/**
 * Write a description of class ArrayDriver here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayDriver
{
    public static void main(String args[]) {
        //create an array with an initializer list
        int[] scores = {88, 72, 95, 64, 91, 77, 83};
        
        //create an array with default values
        int[] emptySlots = new int[5];
        
        ArrayToolbox.curveScores(scores, 10);
        ArrayToolbox.printArray(scores);
        System.out.println();
        ArrayToolbox.printArray(emptySlots);
        
        //ArrayLIndexOutOfBoundsException
        //System.out.println(scores[scores.length]);
    }
}
