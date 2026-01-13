/*Q3. Write a program to find the maximum value from an integer ArrayList.
Explanation:
 You will learn:
How to compare elements
Store maximum value manually
Logical thinking without built-in methods
*/

import java.util.ArrayList;
public class Q3FindMax
{
	public static void main(String x[])
	{
		//creating object of the arrayList class.
		ArrayList al = new ArrayList();
		
		//adding elements in the arraylist.
		al.add(10);  //index 0
		al.add(50);  //index 1
		al.add(75);  //index 2
		al.add(92);  //index 3 
		al.add(66);  //index 4

		//storing elements at index 0 to the maxElement
		int maxElement = (int)al.get(0);
		for(int i=0;i<al.size();i++)
		{
			if((int)al.get(i)>maxElement)
			{	
				maxElement = (int)al.get(i);	
			}
		}
		
		//printing the maximum element.
		System.out.println("Maximum value from the arraylist is "+maxElement);
	}
}