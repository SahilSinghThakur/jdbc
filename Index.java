package Bst;

class Node{
    int data;
    Node left;
    Node right;

    Node(int data){
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
class Build{

    static Node buildNode(Node root,int val){
        if(root == null){
            return new Node(val);
        }
        if(root.data>val){
            root.left = buildNode(root.left, val);
        }
        else{
            root.right=buildNode(root.right, val);
        }
        return root;
    }

    static void search(Node root,int val){
        if(root == null){
            System.out.println("Empty tree...!!");
        }
        if(root.data == val){
            System.out.println("Element found");
        }
        if(val<root.data){
            search(root.left, val);
        }
        if(val>root.data){
            search(root.right, val);
        }
    }

    static int leafCount(Node root){
        if(root == null){
            return 0;
        }
        if(root.left == null && root.right == null){
            return 1;
        }

      return   leafCount(root.left)+leafCount(root.right);

    }

    static int LeafSum(Node root){
        if(root == null){
            return 0;
        }
        if(root.left == null && root.right == null){
            return root.data;
        }

        return LeafSum(root.left)+ LeafSum(root.right);
    }

}

public class Index{
    public static void main(String[] args) {
        int[] arr = {44,3,9,1,6,5,0};
        Node root = null;
        Build list = new Build();
        for(int val:arr){
            root=list.buildNode(root,val);
        }

//        list.search(root, 2);
//
//
//        int count = list.leafCount(root);
//        System.out.println(count);

        int sum = list.LeafSum(root);
        System.out.println(sum);

    }
}