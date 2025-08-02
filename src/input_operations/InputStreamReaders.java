package input_operations;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class InputStreamReaders {
	public static void main(String[] args) {

		try {
			BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.println("----------------- enter about youself ---------------");
			
			System.out.println("enter your name ");
			String name = br.readLine();
			
			System.out.println("enter your company name ");
			String companyName = br.readLine();
			
			System.out.println("Your salary ");
			String salary = br.readLine();
			
			System.out.println("______++++++_______=======______++++++_______=====________+++++++\n");
			System.out.println("name : " +name );
			System.out.println("companyName : " + companyName);
			System.out.println("salary :" + salary);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
}
