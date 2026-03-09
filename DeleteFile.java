package file;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {
		File f =new File("C:\\\\TASKS\\\\Week 3\\\\selvendhiran\\\\test.txt");
		if(f.exists()==true) {
			
			System.out.println("File deleted "+f.delete());
		}
		System.out.println("File present "+f.exists());
	}

}
