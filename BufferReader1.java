package file;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferReader1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File file = new File("C:\\TASKS\\Week 2\\abc.txt");
		FileWriter fw = new FileWriter(file,true);
		BufferedWriter bw = new BufferedWriter(fw);
		
		bw.write("Selva");
		bw.newLine();
		bw.write("nishanth");
		bw.newLine();
		bw.write("Ravi");
		bw.flush();
		bw.close();
		
		FileReader fr = new FileReader(file);
		BufferedReader br = new BufferedReader(fr);
		String str =br.readLine();
		int linecnt = 0;
		while(str!=null) {
			linecnt++;
			System.out.println(str);
			str = br.readLine();
		}
		System.out.println(linecnt);
		
		
	}

}
