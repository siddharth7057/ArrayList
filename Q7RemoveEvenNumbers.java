/*Q7. Write a java program to Remove all even numbers from an integer ArrayList.
Explanation:
 This teaches:
Removing elements using remove(index)
Handling shifting of elements after removal
Reverse loop concept
*/

import java.util.ArrayList;
public class Q7RemoveEvenNumbers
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
		al.add(6);  //even

		//traversing through the entire arraylist to find the even numbers and then remove them.
		for(int i=0;i<al.size();i++)
		{
			if((int)al.get(i) % 2 == 0)
			{
				al.remove(i);
			}
		}
	
		//displaying the arraylist after even element removal
		for(int i=0;i<al.size();i++)
		{
			System.out.print((int)al.get(i) + " ");
		}
	}
}