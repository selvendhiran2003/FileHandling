package file;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Hello {

	public static void main(String[] args) {
		
		try {
			FileWriter fw = new FileWriter("Output.txt");
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(" Hai broo");
			bw.newLine();
			bw.write("Hey bro");
			bw.close();
			System.out.println("Succcess");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
