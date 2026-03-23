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
        return isBSTUtil(root, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
    boolean isBSTUtil(tNode node, int min, int max){
        if(node == null) return true;
        if(node.key <= min || node.key >= max) return true;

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
        
    }
}