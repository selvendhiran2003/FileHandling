package file;

import java.io.File;

public class ListFiles {

	public static void main(String[] args) {
		
		File f = new File("C:\\TASKS");
		
		String[] ListedFiles = f.list();
		for(String files: ListedFiles) {
		System.out.println(files);
		}
		
	}

}
