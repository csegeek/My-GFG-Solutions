/* Structure of Binary Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = this.right = null;
    }
}*/

class Solution {
    public ArrayList<Integer> leftView(Node root) {
        // code here
        ArrayList<Integer> resp=new ArrayList<Integer>();
        traverse(root,0,resp);
        return resp;
    }
    
    private void traverse(Node root,int level,ArrayList<Integer> resp){
        if(root==null) return;
        if(level==resp.size()) resp.add(root.data);
        traverse(root.left,level+1,resp);
        traverse(root.right,level+1,resp);
    }
}