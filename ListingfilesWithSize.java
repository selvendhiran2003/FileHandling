package file;

import java.io.File;

public class ListingfilesWithSize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		File file = new File("C:\\TASKS\\CIRCLE");
		File[] ff = file.listFiles();
		for(File f: ff) {
			if(f.length()<500) {
				System.out.println(f+" "+f.length());
			}
		}
		
	}

}
