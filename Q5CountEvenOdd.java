/*Q5. Store numbers in an ArrayList and count how many are even and how many are odd.
Explanation:
 This helps practice:
Modulus operator %
Condition-based counting
Iteration over collections
*/

import java.util.ArrayList;
public class Q5CountEvenOdd
{
	public static void main(String x[])
	{
		//creating object of the ArrayList class.
		ArrayList al = new ArrayList();

		//adding elements in the arraylist.
		al.add(1);  //odd
		al.add(2);  //even
		al.add(3);  //odd
		al.add(4);  //even
		al.add(5);  //odd

		//setting countEven and CountOdd variable to 0.
		int countEven = 0;
		int countOdd = 0;
		
		for(int i=0;i<al.size();i++)
		{
			if((int)al.get(i) % 2 == 0)
			{
				countEven++;
			}
			else
			{
				countOdd++;
			}
		}
		
		//printing the number of even and odd element.
		System.out.println("Even : "+countEven);
		System.out.println("Odd : "+countOdd);
	}
}