package input_operations;

import java.io.FileInputStream;

public class ReadPDF {
	/*
	 * it will show error because if we want to read PDF file then we have to add
	 * dependecy in our pom.xml and it can not load in normal java project.
	 * 
	 * {
	 * <dependency> <groupId>org.apache.pdfbox</groupId>
	 * <artifactId>pdfbox</artifactId> <version>2.0.30</version> </dependency>
	 * }
	 */
	
	public static void main(String[] args) {
		try {
//			File file = new File("sample.pdf");
//			PDDocument document = PDDocument.load(file);
//
//			PDFTextStripper pdfStripper = new PDFTextStripper();
//			String text = pdfStripper.getText(document);
//
//			System.out.println("PDF Content:\n" + text);

//			document.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
