package file;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
public class FileCopy {

	public static void main(String[] args) throws IOException {
		
		InputStream input = new FileInputStream("C:\\TASKS\\Week 2\\NGU.jpg");
		OutputStream output = new FileOutputStream("C:\\TASKS\\Week 2\\NeverGiveUp.jpg");
		
		int content = input.read();
		
		while(content != -1) {
			output.write(content);
			content = input.read();
		}
		output.flush();
	}

}
