package main;

import java.util.Scanner;

public class PacunActivity1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("\n ___________________ 1D ARRAYS HIGHEST AND LOWEST __________________ \n");
		
		System.out.print(" The size of your array:\t");
		int size = sc.nextInt();
		
		System.out.println();
		
		int[] num_storage = new int[size];
		
		for(int i = 0; i < num_storage.length; i++)
		{
			System.out.print(" Value of INDEX [" + i + "]:\t");
			num_storage[i] = sc.nextInt();
		}
		
		System.out.println("\n =================== ALL OF THE VALUES =================== \n");
		
		for(int i = 0; i < num_storage.length; i++)
		{
			System.out.print(" " + num_storage[i] + "\t");
		}
		
		System.out.println();

		int max = num_storage[0];
		int min = num_storage[0];
		
		for(int i = 0; i < num_storage.length; i++)
		{
			if(num_storage[i] > max)
			{
				max = num_storage[i];
			}
			
			if(num_storage[i] < min)
			{
				min = num_storage[i];
			}
		}
		
		System.out.println("\n ==================== HIGHEST AND LOWEST VALUE ================== \n");
		
		System.out.println(" Highest Value :\t" + max);
		System.out.println(" Lowest Value  :\t" + min);
		
		System.out.println();
		
		for(int i = 0; i < num_storage.length; i++)
		{
			if(num_storage[i] == max)
			{
				System.out.printf(" The Value%3d%s%d%s", max, " is found at INDEX [", i, "].");
			}
		}
		
		System.out.println();
		
		for(int i = 0; i < num_storage.length; i++)
		{
			if(num_storage[i] == min)
			{
				System.out.printf(" The Value%3d%s%d%s ", min, " is found at INDEX [", i, "].");
			}
		}
		
		System.out.println();
		
		System.out.println("\n ___________________ 1D ARRAYS HIGHEST AND LOWEST __________________ \n");
	}

}
