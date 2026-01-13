/*Q8. Write a java program to Reverse an integer ArrayList without using inbuilt reverse method.
Explanation:
 This improves:
Index manipulation
Swapping logic
Understanding list size
*/

import java.util.ArrayList;
public class Q8ReverseArrayList
{
	public static void main(String x[])
	{
		//creating object of the ArrayList class.
		ArrayList al = new ArrayList();
		
		//adding elements in the arraylist.
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		//displaying the arraylist before reversing.
		System.out.println("Displaying elements before reversing the arraylist.");
		for(int i=0;i<al.size();i++)
		{
			System.out.print((int)al.get(i) + " ");
		}
		
		int start = 0;
		int end = al.size() - 1;
		
		//swapping logic.
		while(start<end)
		{
			
		}
	}
}