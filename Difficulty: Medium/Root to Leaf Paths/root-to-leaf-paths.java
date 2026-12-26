/* Definition for Node
class Node
{
    int data;
    Node left;
    Node right;
    Node(int val)
    {
        this.data = val;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public ArrayList<ArrayList<Integer>> paths(Node root) {
        // code here
        ArrayList<ArrayList<Integer>> resp=new ArrayList<>();
        getPath(root,resp,new ArrayList<>());
        return resp;
        
    }
    
    public void getPath(Node root, ArrayList<ArrayList<Integer>> resp,ArrayList<Integer> temp){
        temp.add(root.data);
        if(isLeaf(root)){
            resp.add(new ArrayList<>(temp));
            temp.remove(temp.size()-1);
            return;
        }
         if(root.left !=null){
            getPath(root.left,resp,temp);
         }
         if(root.right !=null){
            getPath(root.right,resp,temp);
         }
         temp.remove(temp.size()-1);
         
    }
    
    private boolean isLeaf(Node node){
        return node.left==null && node.right==null;
    }
    
}