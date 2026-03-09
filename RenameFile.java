package file;

import java.io.File;

public class RenameFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//already presented file  
		File f = new File("C:\\\\TASKS\\\\Week 3\\\\selvendhiran\\\\test.txt");
		
		//i want to change name of the file
		File fnew = new File("C:\\\\TASKS\\\\Week 3\\\\selvendhiran\\\\Shiva.tx");

		if(f.exists()==true) {
			System.out.println("File renamed "+f.renameTo(fnew));
		}
		System.out.println("File Name "+fnew.getName());
	}

}
