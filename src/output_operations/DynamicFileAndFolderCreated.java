package output_operations;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class DynamicFileAndFolderCreated {
	public static void main(String[] args) {

//		existing data file
		String sourcePath = "Introduction_ NeerajVerma.txt";

//		Destination folder
		String destfolder = "File_Input_Output_Stream_Methods_Use/dynamicOutputFolder";

//		destination file where we want to write the data 

		String destFile = "dynamicFile.txt";

		try {
			File folder = new File(destfolder);
			if (!folder.exists()) {
				boolean created = folder.mkdirs();
				if (created) {
					System.out.println("folder is created successfully :) ");
				} else {
					System.out.println("folder is not created :");
				}
			}

//			read data from source data
			Path readData = Paths.get(sourcePath);

			byte[] data = Files.readAllBytes(readData);

			//  Write data to destination file in new folder
			Path destinationPath = Paths.get(destfolder, destFile);
			Files.write(destinationPath, data);

			System.out.println("File copied successfully to: " + destinationPath.toAbsolutePath());

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
