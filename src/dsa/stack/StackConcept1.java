package dsa.stack;

import java.util.Stack;

public class StackConcept1 {

    int[] arrForGreaterToRight;
    int[] arrForGreaterToLeft;
    public StackConcept1(){
        arrForGreaterToRight = new int[]{3, 0, 0, 2, 1, 4};
        arrForGreaterToLeft = new int[]{5, 0, 4, 2, 1, 3};

    }

    public int findNearestGreaterElementToRight(int ele) {
        Stack<Integer> stack = new Stack<>();
        for(int i = arrForGreaterToRight.length-1; i>=0; i--) {
            if(arrForGreaterToRight[i]!=ele) {
                stack.push(arrForGreaterToRight[i]);
            } else {
                break;
            }
        }

        while(!stack.isEmpty()) {
            if(stack.peek() > ele) {
                return stack.pop();
            }

            stack.pop();
        }

        return -1;
    }

    public int findNearestGreaterElementToLeft(int ele) {
        Stack<Integer> stack = new Stack<>();
        for (int j : arrForGreaterToLeft) {
            if (j != ele) {
                stack.push(j);
            } else {
                break;
            }
        }

        while(!stack.isEmpty()) {
            if(stack.peek() > ele) {
                return stack.pop();
            }

            stack.pop();
        }

        return -1;
    }

    public int findNearestSmallerElementToRight(int ele) {
        Stack<Integer> stack = new Stack<>();
        for(int i = arrForGreaterToRight.length-1; i>=0; i--) {
            if(arrForGreaterToRight[i]!=ele) {
                stack.push(arrForGreaterToRight[i]);
            } else {
                break;
            }
        }

        while(!stack.isEmpty()) {
            if(stack.peek() < ele) {
                return stack.pop();
            }

            stack.pop();
        }

        return -1;
    }

    public int findNearestSmallerElementToLeft(int ele) {
        Stack<Integer> stack = new Stack<>();
        for (int j : arrForGreaterToLeft) {
            if (j != ele) {
                stack.push(j);
            } else {
                break;
            }
        }

        while(!stack.isEmpty()) {
            if(stack.peek() < ele) {
                return stack.pop();
            }

            stack.pop();
        }

        return -1;
    }

}
