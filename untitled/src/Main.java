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
}