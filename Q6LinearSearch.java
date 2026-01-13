/*Q6. Write a java program to Check whether a given number exists in an ArrayList.
Explanation:
 You learn:
Linear search logic
Use of flag variable
Comparison using loop
*/

import java.util.Scanner;
import java.util.ArrayList;
public class Q6LinearSearch
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		
		//creating the object of the ArrayList class.
		ArrayList al = new ArrayList();
		
		//adding elements in the arraylist.
		al.add(24);  //0
		al.add(36);  //1 
		al.add(12);  //2
		al.add(34);  //3
		al.add(56);  //4
		al.add(26);  //5
		al.add(27);  //6

		//target element.
		System.out.println("Enter element to be found.");
		int target = sc.nextInt();

		//linear search logic.
		
		//setting the flag variable to false.
		boolean isFound = false;  
		
		//tracking the index at which the element will be found.");
		int found_index = 0;
		
		for(int i=0;i<al.size();i++)
		{
			if((int)al.get(i)==target)
			{
				isFound = true;
				found_index = i;
				break;
			}
		}
		
		//printing.
		if(isFound)
		{
			System.out.println("Element found at index " + found_index);
		}
		else
		{
			System.out.println("Element not found.");
		}
	}
}