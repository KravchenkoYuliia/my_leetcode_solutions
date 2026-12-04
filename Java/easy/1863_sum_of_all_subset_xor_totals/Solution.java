class Solution {

	private static int     XORSum = 0;

	public static int	subsetXORSum( int[] nums ) {

		XORSum = 0;
		backtrack( 0, 0, nums );
		return XORSum;

	}

	private static void	backtrack( int currentSubsetXOR, int start, int[] nums ) {

		for ( int i = start; i < nums.length; i++ ) {

			int     newSubsetXOR = nums[i] ^ currentSubsetXOR;
			XORSum += newSubsetXOR;
			backtrack( newSubsetXOR, i + 1, nums );

		}
	}
}