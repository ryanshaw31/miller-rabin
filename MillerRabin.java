import java.util.Random;

/**
 * Ryan Shaw, Hayden Seiberlich, and Christian Torrazo
 */
public class MillerRabin {
	
	/**
	* Tests if n is a prime number.  Returns False if n is
    * definitely a composite.  Returns True if n might be a prime
    * number.
	*
    * @param n the number to test for primality.
	*/
	public static boolean millerRabin(int n) {
		
		// Cases where numbers cannot be prime
		if (n < 2) {
			return false;
		}

		if (n == 2 || n == 3) {
			return true;
		}

		if ((n & 1) == 0) {
			return false;
		}

		// Algorithm line 1
		int k = 0;
		int q = n - 1;

		while ((q & 1) == 0) {
			q >>= 1;
			k++;
		}

		// Algorithm line 2
		java.util.Random random = new java.util.Random();
		int a = random.nextInt(n - 3) + 2;

		// Algorithm line 3


		// Algorithm line 4


		// Algorithm line 5
		

		return false;
	}
	
	/**
	* Tests if n is a prime number.  If this function returns False,
    * then n is definitely a prime number.  If this function returns True,
    * then the probability that n is a prime number is at least p.
	*
	* @param n the number to test for primality.
	* @param p target probability.
	*/
	public static boolean isProbablyPrime(int n, double p) {
		return false;
	}
	
	public static void main(String[] args) {
		System.out.println(millerRabin(1));
		System.out.println(millerRabin(2));
		System.out.println(millerRabin(3));
		System.out.println(millerRabin(4));
		System.out.println(millerRabin(5));
	}
	
}