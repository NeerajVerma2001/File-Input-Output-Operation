package input_operations;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderFile {
	public static void main(String[] args) {
		/*
		 * 
		 * Read data through the File
		 * 
		 */
		
		
		String path = "Introduction_ NeerajVerma.txt";
		
		try(BufferedReader br = new BufferedReader(new FileReader(path))) {
			String line ;
			while((line = br.readLine())!=null) {
				System.out.println(line);
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
