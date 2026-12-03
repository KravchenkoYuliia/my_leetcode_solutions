import java.util.List;

public class Main {

    public static void  main( String[] args ) {

        List<String>    result = Solution.readBinaryWatch( 1 );
        Main.printListOfStrings( result );

    }

    static void printListOfStrings( List<String> list ) {

        for ( int i = 0; i < list.size(); i++ )
            System.out.println( list.get(i) );

    }
}