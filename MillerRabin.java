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
		long x = modPow(a, q, n); 	// Calculates a^q mod n without BigInteger

		if (x == 1 || x == n - 1) {
			return true; // if a^q mod n = 1, n might be prime
		}


		// Algorithm line 5
		for (int i = 1; i < k; i++) {		 // Loop through k-1 times, squaring x each time
			x = (int) (((long) x * x) % n);

			if (x == n - 1) {
				return true;
			}

			if (x == 1) {
				return false;
			}
		}

		// Since all checks passed, n is definitely composite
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

	private static long modPow(long base, long exp, int mod) {
		long result = 1;
		base = base % mod;

		while (exp > 0) {
			if ((exp & 1) == 1) {
				result = (result * base) % mod;
			}
			exp >>= 1;
			base = (base * base) % mod;
		}

		return result;
	}
	
	public static void main(String[] args) {
		for (int i = 1; i < 26; i++) {
			System.out.println(i + " is prime? " + isProbablyPrime(i, 0.99));
		}
	}
	
}