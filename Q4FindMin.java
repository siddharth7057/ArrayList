/*Q4. Create an ArrayList and find the minimum element.
Explanation:
 Similar to max logic, this improves:
Conditional checking
Traversal logic
*/

import java.util.ArrayList;
public class Q4FindMin
{
	public static void main(String x[])
	{
		//creating object of the ArrayList class.
		ArrayList al = new ArrayList();

		//adding elements in the arraylist.
		al.add(10);
		al.add(75);
		al.add(65);
		al.add(2);
		al.add(33);
		
		//storing the element at index 0 in the minElement.
		int minElement = (int)al.get(0);

		for(int i=0;i<al.size();i++)
		{
			if((int)al.get(i)<minElement)
			{
				minElement = (int)al.get(i);
			}
		}

		//printing the minimum element.
		System.out.println("Minimum element from the arraylist is : "+minElement);
		 
	}
}