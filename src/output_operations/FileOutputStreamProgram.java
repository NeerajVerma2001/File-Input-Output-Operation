package output_operations;

import java.io.FileOutputStream;

public class FileOutputStreamProgram {
	public static void main(String[] args) {
		String data = "Hey, This is written using FileOutputStream!";
		try {
			// Step 1: Create output stream to file
			FileOutputStream outputStream = new FileOutputStream("FileOutputStreamFile.txt");

			// Step 2: Convert string to byte array
			byte[] bytes = data.getBytes();

			// Step 3: Write bytes to file
			outputStream.write(bytes);

			// Step 4: Close the stream
			outputStream.close();
			System.out.println("written successfully !");

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}
