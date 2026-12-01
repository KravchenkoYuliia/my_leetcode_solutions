import java.util.List;
import java.util.ArrayList;

public class Main {

	public static void main( String[] args ) {
		
		TreeNode	root = new TreeNode( 1 );
		root.left = new TreeNode( 2 );
		root.right = new TreeNode( 3 );
		root.left.right = new TreeNode( 5 );

		List<String>	result = Solution.binaryTreePaths( root );
		Main.printListOfStrings( result );
		//Main.printTree( root );
	}

	static void printListOfStrings( List<String> list ) {

		for ( int i = 0; i < list.size(); i++ ) {
			System.out.println( list.get(i) );
		}

	}

	static void printTree( TreeNode node ) {

		if ( node == null )
				return ;

		System.out.print( node.val + "->" );
		
		printTree( node.left );
		printTree( node.right );

	}
}