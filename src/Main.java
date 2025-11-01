import dsa.stack.StackConcept1;

public class Main {

    public static void main(String[] args) {

//        ArrayPractice arrayPractice = new ArrayPractice();
//        arrayPractice.missingNumberInAnArray(arrayPractice.arrayOfMissing);

        StackConcept1 concept1 = new StackConcept1();
        System.out.println(concept1.findNearestGreaterElementToRight(3));
        System.out.println(concept1.findNearestGreaterElementToLeft(3));

        System.out.println(concept1.findNearestSmallerElementToLeft(2));
        System.out.println(concept1.findNearestSmallerElementToRight(2));
    }
}