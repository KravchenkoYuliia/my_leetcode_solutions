import java.util.List;
import java.util.ArrayList;

class Solution {
    
    public static List<String> binaryTreePaths( TreeNode root ) {
        
        List<String>    result = new ArrayList<>();
        StringBuilder   path = new StringBuilder();

        go_deeper( root, path, result );
        return result;
    }

    static void go_deeper( TreeNode node, StringBuilder path, List<String> result ) {

        int len = path.length();
        path.append( node.val );

        if ( node.left == null && node.right == null ) {
            result.add( path.toString() );
        }
        else {
            path.append( "->" );

            if ( node.left != null )
                go_deeper( node.left, path, result );
            if ( node.right != null )
                go_deeper( node.right, path, result );
        }
        
        path.setLength( len );

    }
}