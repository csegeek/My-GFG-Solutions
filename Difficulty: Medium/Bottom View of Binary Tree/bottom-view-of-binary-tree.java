/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;

    }
}
*/

class Solution {
    public ArrayList<Integer> bottomView(Node root) {
        // code here
              ArrayList<Integer> result =new ArrayList<>();
              Queue<Pair> q=new LinkedList<>();
              TreeMap<Integer,Integer> map=new TreeMap<>();
              q.offer(new Pair(0,root));
              while(!q.isEmpty()){
                  Pair current=q.poll();
                  int col=current.col;
                  Node node=current.node;
                //   if(!map.containsKey(col)){
                //   map.put(col,node.data);   
                //   }
                map.put(col,node.data);
                
                  if(node.left!=null){
                      q.offer(new Pair(col-1,node.left));
                  }
                  if(node.right!=null){
                      q.offer(new Pair(col+1,node.right));
                  }
              }
              for(Integer val:map.values()){
                  result.add(val);
              }
              return result;

          }
          class Pair{
              int col;
              Node node;
              public Pair(int col,Node node){
                  this.col=col;
                  this.node=node;
              }
          }
    }
