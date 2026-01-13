/*Q7. Write a java program to count how many prime numbers are present in an ArrayList.
Explanation
For each number:
• Check divisibility from 2 to n-1
• If divisible → not prime
• Count primes
*/

import java.util.ArrayList;
public class CountPrimeNumbers
{
	public static void main(String x[])
	{
		ArrayList al = new ArrayList();
		al.add(2); //prime
		al.add(10);
		al.add(13); //prime
		al.add(23); //prime
		al.add(99);
		al.add(31); //prime

		int count = 0;
		
		for(int i=0;i<al.size();i++)
		{
			int element = (int)al.get(i);
			boolean isPrime = true;
		
			for(int j=2;j<element;j++)
			{
				if(element % j == 0)
				{
					isPrime = false;
					break;
				}
			}
			if(isPrime)
			{
				count++;
			}
		}
		System.out.println("Count of prime numbers is : "+count);
	}
}
	