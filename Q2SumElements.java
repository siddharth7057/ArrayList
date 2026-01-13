/*Q2. Create an ArrayList of integers and calculate the sum of all elements.

	Explanation:
	 This question practices:
Iterating over ArrayList
Performing arithmetic operations
Using get(index) method
*/

import java.util.ArrayList;
public class Q2SumElements
{
	public static void main(String x[])
	{
		//creating the ArrayList object
		ArrayList al = new ArrayList();
		
		//adding elements in the arraylist.
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		int sum = 0;
		
		//calculating sum of each element.
		for(int i=0;i<al.size();i++)
		{
			sum = sum + (int)al.get(i);
		}
		
		//printing the sum.
		System.out.println("Sum : "+sum);
	}
}