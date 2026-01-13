/*Q1. Create an ArrayList of integers. Add 5 numbers and display all elements using a loop.
Explanation:
	This helps you understand:
How to declare an ArrayList
How to add elements using add()
How to traverse an ArrayList using for loop
*/

import java.util.ArrayList;
class Q1DisplayArrayListElements
{
	public static void main(String x[])
	{
		//creating object of ArrayList class.
		ArrayList al = new ArrayList();
		
		//adding elements in the arraylist using the add() method.
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);

		//printing every element of the arraylist.
		for(int i=0;i<al.size();i++)
		{
			int value = (int)al.get(i);
			System.out.println(value);
		} 
	}
}