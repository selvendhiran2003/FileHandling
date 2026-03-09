package file;

import java.io.File;

public class ListingExtentionFiles {

	public static void main(String[] args) {
		
		File file = new File("C:\\TASKS\\Week 2");
		
		File[] fileFolders = file.listFiles();
		for(File ff : fileFolders) {
			if(ff.getName().endsWith(".txt")) {
				System.out.println(ff);
			}
		}
 		
	}

}
