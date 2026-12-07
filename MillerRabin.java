import java.math.BigInteger;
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
		int x = BigInteger.valueOf(a)                                  	// Converts a to a Big Integer
				.modPow(BigInteger.valueOf(q), BigInteger.valueOf(n))	// Raises a to the power of q mod n
				.intValue(); 											// Converts the values back into Int
		
		if (x == 1) {
			return true; // if a^q mod n = 1, n might be prime
		}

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
		// Handle all edge cases right away
		if (n <= 1 || n == 4) {
			return false;
		}
		if (n <= 3) {
			return true;
		}
		if (n % 2 == 0) {
			return false;
		}

		// Edge case for probability bounds
		if (p <= 0) {
			return true;
		}
		if (p >= 1) {
			p = 0.99999999999999999; // Ensure this isn't 1 so we don't end up with log 0 please
		}

		// Calculate necessary iterations of k
		int k = (int) Math.ceil(Math.log(1.0 - p) / Math.log(0.25));
		k = Math.max(1, k); // This guarantees at least 1 round runs

		//Run MillerRabin k times. If any round fails, this is definitely a composite number.
		for (int i = 0; i < k; i++) {
			if (!millerRabin(n)) {
				return false;
			}
		}

		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(millerRabin(1));
		System.out.println(millerRabin(2));
		System.out.println(millerRabin(3));
		System.out.println(millerRabin(4));
		System.out.println(millerRabin(5));
	}
	
}