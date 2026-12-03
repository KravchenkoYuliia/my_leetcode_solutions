import java.util.List;
import java.util.ArrayList;

class Solution {
	
	private static final int[]		LEDs = { 1, 2, 4, 8, 1, 2, 4, 8, 16, 32 };

	public static List<String>  readBinaryWatch( int turnedOn ) {

		List<String>    result = new ArrayList<>();
	
		backtrack( turnedOn, 0, 0, 0, result );
		return result;

	}

	static	void	backtrack( int leftToTurnOn, int start, int h, int m, List<String> result ) {

		if ( h > 11 || m > 59 )
			return ;
		
		if ( leftToTurnOn == 0 ) {
			result.add( h + ":" + ( m < 10 ? "0" : "" ) + m );
			return ;
		}
		
		for ( int i = start; i <= LEDs.length - leftToTurnOn; i++ ) {
			if ( i < 4 )
				backtrack( leftToTurnOn - 1, i + 1, h + LEDs[i], m, result );
			else 
				backtrack( leftToTurnOn - 1, i + 1, h, m + LEDs[i], result );
		}
	}
}