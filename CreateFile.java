package file;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File f =new File("C:\\TASKS\\Week 3\\selvendhiran\\test.txt");
		
		if(f.exists()==false) {
			boolean created = f.createNewFile();
			System.out.println("File created "+created);
		}
	}

}
