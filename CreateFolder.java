package file;

import java.io.File;

public class CreateFolder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File f = new File("C:\\TASKS\\Week 3\\selvendhiran\\selva\\sel");
		
		System.out.println("Folder is "+f.exists());
		if(f.exists()==false) {
			f.mkdirs();
		}
		System.out.println("Folder is "+f.exists());
	}

}
