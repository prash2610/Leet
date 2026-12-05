import java.util.ArrayList;
import java.util.List;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {

    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

public class Leet257 {

    public static void main(String[] args) {
        TreeNode t=new TreeNode(10);
        TreeNode tl=new TreeNode(20);
        t.left=tl;
        TreeNode tr=new TreeNode(30);
        t.right=tr;
        TreeNode tlr=new TreeNode(25);
        tl.right=tlr;
        System.out.println(pathFun(t, new ArrayList<>(), new StringBuilder()));
    }

    public  static List<String> pathFun(TreeNode root,ArrayList<String> res, StringBuilder path){
        if (root.left==null && root.right==null) {
            path.append(root.val);
            res.add(path.toString());
            path.setLength(0);
            return res;
        }
        if(root.left!=null){
            pathFun(root.left,res,path.append(root.val+"->"));
        }
        if(root.right!=null){
            pathFun(root.right, res,path.append(root.val+"->"));
        }
        return res;
    }
}

