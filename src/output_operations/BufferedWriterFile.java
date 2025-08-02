package output_operations;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class BufferedWriterFile {
	public static void main(String[] args) {

		String path = "outputfile.txt";

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
			bw.write("Hey, I am Neeraj Verma . " + "I have done BTech "
					+ "in Computer Science and Engineering Stream.\n "
					+ "This is Buffered Writer program where \n I am using "
					+ "FileWriter for writing content in my .txt file.");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
