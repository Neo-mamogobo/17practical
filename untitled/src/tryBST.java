import java.util.*;

class tNode {
    int key;
    tNode left, right;

    public tNode(int item){
        key = item;
        left = right = null;
    }
}

class BST{
    tNode root;

    tNode insertRec(tNode root, int key){
        if(root==null){
            return new tNode(key);
        }
        if(key < root.key)
            root.left = insertRec(root.left, key);
        else if(key > root.key)
            root.right = insertRec(root.right, key);

        return root;
    }
    void insert(int key){
        root = insertRec(root, key);
    }

    void isBalance(int start, int end){
        if(start > end) return;

        int mid = (start + end)/2;
        insert(mid);

        isBalance(start, mid-1);
        isBalance(mid+1, end);
    }

    boolean isBST(){
        return isBSTUtil(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }
    boolean isBSTUtil(tNode node, int min, int max){
        if(node == null) return true;
        if(node.key <= min || node.key >= max) return false;

        return isBSTUtil(node.left, min, node.key) && isBSTUtil(node.right, node.key, max);
    }
    tNode deleteRec(tNode root, int key){
        if(root == null) return root;
        if(key < root.key)
            root.left = deleteRec(root.left, key);
        else if(key > root.key)
            root.right = deleteRec(root.right, key);
        else{
            if(root.left == null)
                return root.right;
            else if(root.right == null)
                return root.left;

            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return  root;
    }
    int minValue(tNode root){
        while (root.left != null) {
            root = root.left;
        }
        return root.key;
    }
    void delete(int key){
        root = deleteRec(root, key);
    }
    void removeEven(){
        root = removeEvenRec(root);
    }
    tNode removeEvenRec(tNode node){
        if(node == null) return null;

        node.left = removeEvenRec(node.left);
        node.right = removeEvenRec(node.right);

        if(node.key % 2 == 0){
            return deleteRec(node, node.key);
        }
        return node;
    }
}

public class tryBST {
    static double average(long[] arr){
        double sum = 0;
        for(long X : arr) sum += X;
        return sum / arr.length;
    }
    static double stdDev(long[] arr, double avg){
        double sum = 0;
        for(long X : arr){
            sum += Math.pow(X - avg, 2);
        }
        return Math.sqrt(sum/ arr.length);
    }
    public static void main(String[] arr){
        int testn = 7;
        int testMax = (int)Math.pow(2, testn) - 1;
        System.out.println("Test phase of n=7");
        BST testTree = new BST();
        testTree.isBalance(1, testMax);

        if(testTree.isBST()){
            System.out.println("BST is built");
        }else{
            System.out.println("BST is not built");
        }

        testTree.removeEven();
        System.out.println("even numbers removed");

        int n = 20;
        int maxValue = (int)Math.pow(2, n) - 1;
        int runs = 30;
        long[] populate = new long[30];
        long[] delete = new long[30];

        System.out.println("\nfinal phase");

        for(int i = 0; i < runs; i++){
            BST tree =  new BST();

            long start = System.currentTimeMillis();
            for(int j = 0; j < 16; j++){
                tree.isBalance(1, maxValue);
            }
            long end = System.currentTimeMillis();
            populate[i] = end - start;

            if(!tree.isBST()){
                System.out.println("not BST");
                return;
            }
            start = System.currentTimeMillis();
            for(int j = 0; j < 55; j++){
                tree.removeEven();
            }
            end = System.currentTimeMillis();
            delete[i] = end - start;
        }
        double avgPop = average(populate);
        double stdPop = stdDev(populate, avgPop);

        double avgDel = average(delete);
        double stdDel = stdDev(delete, avgDel);

        System.out.println("-------------------------------------------------------------");
        System.out.println("Method " + "number of keys " + "average(ms) " + "std ");
        System.out.println("population " + maxValue + " " + avgPop + " " +  stdPop);
        System.out.println("delete evens " + maxValue + " " + avgDel + " " +  stdDel);
    }

}