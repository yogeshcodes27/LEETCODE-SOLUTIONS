/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
       
       if(root==null) return "";
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        String s="";
        while(!q.isEmpty()){
            TreeNode temp;
            temp=q.poll();
            if(temp==null){
            s+="#,";
            continue;
            }
            s+=temp.val+",";
            q.add(temp.left);
            q.add(temp.right);
            
        }
        return s;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
           if(data == null || data.isEmpty()) return null;
        String[] arr=data.split(",");
        Queue<TreeNode> q=new LinkedList<>();
        TreeNode root=new TreeNode(Integer.parseInt(arr[0]));
        q.add(root);
        int i=1;
        while(!q.isEmpty()||i<arr.length){
            TreeNode temp=q.poll();
            if(!arr[i].equals("#")){
                temp.left=new TreeNode(Integer.parseInt(arr[i]));
                q.add(temp.left);
            }
            i++;
            if(!arr[i].equals("#")){
                temp.right=new TreeNode(Integer.parseInt(arr[i]));
                q.add(temp.right);
            }
            i++;

        }
        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));