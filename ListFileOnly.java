package file;

import java.io.File;

public class ListFileOnly {

	public static void main(String[] args) {
		File f = new File("C:\\TASKS");
		File[] fileFolders = f.listFiles();
		
		for(File ff:fileFolders)
			if(ff.isDirectory())
				System.out.println(ff);
	}

}
