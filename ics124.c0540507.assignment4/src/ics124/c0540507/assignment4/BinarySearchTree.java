package ics124.c0540507.assignment4;
import ics124.assignment4.*;

public class BinarySearchTree extends BstBase {

    @Override
    public void insert(int x) {
        BstNode u = new BstNode(x);
        BstNode runner = root;
        BstNode parent = null;
        while(runner != null && runner.x != u.x){
            parent = runner;
            if (u.x == runner.x){
                throw new BstDuplicateKeyException(x);
            }else if(u.x < runner.x){
                runner = runner.left;
            }else{
                runner = runner.right;
            }
        }
        u.parent = parent;
        if (parent == null){
            root = u;
        }else if(u.x < parent.x){
            parent.left = u;
        }else{
            parent.right = u;
        }
    }

    @Override
    public void delete(int x) {
       BstNode u = find(x);
       if(u == null){
           throw new BstMissingKeyException(u + " Not found in tree");
       }
       if(u.left == null || u.right == null){
           splice(u);
       }else{
           BstNode w = min(u.right);
           u.x = w.x;
           splice(w);
    }
    }

    @Override
    public BstNode succ(BstNode node) {
        if(node == null){
            return null;
        }
        if(node.right != null){
            return min(node.right);
        }
        BstNode y = node.parent;
        while(y != null && node == y.right){
            node = y;
            y = y.parent;
        }
        return y;
    }

    @Override
    public BstNode pred(BstNode node) {
        if(node == null){
            return null;
        }
        if(node.left != null){
            return max(node.left);
        }
        BstNode y = node.parent;
        while(y != null && node == y.left){
            node = y;
            y = y.parent;
        }
        return y;
    }

    @Override
    public void splice(BstNode node) {
        if(node.left != null && node.right != null){
            throw new BstIllegalOperationException("Cannot splice with 2 children");
        }
        BstNode child;
        if(node.left != null){
            child = node.left;
        }else{
            child = node.right;
        }
        BstNode p;
        if(node == root){
            root = child;
            p = null;
        }else{
            p = node.parent;
            if(p.left == node){
                p.left = child;
            }else{
                p.right = child;
            }
        }
        if(child != null){
            child.parent = p;
        }
    }

    @Override
    public BstNode rotateLeft(BstNode tree) {
        BstNode temp =  tree;
        
        tree = tree.right;
        temp.right = tree.left;
        tree.left = temp;
        if(temp.right != null){
            temp.right.parent = temp;
        }
        tree.parent = temp.parent;
        temp.parent = tree;
        return tree;
    }

    @Override
    public BstNode rotateRight(BstNode tree) {
        BstNode temp = tree;
        tree = tree.left;
        temp.left = tree.right;
        tree.right = temp;
        if(temp.left != null){
            temp.left.parent = temp;
        }
        tree.parent = temp.parent;
        temp.parent = tree;
        return tree;
    }

}
