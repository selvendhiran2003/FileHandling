package file;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateFile1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File f = new File("C:\\TASKS\\Week 2\\abc.txt");
		f.createNewFile();
		FileWriter wr = new FileWriter(f);
		wr.write("Selva");
		wr.close();
	}

}
