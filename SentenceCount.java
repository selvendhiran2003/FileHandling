package file;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;



public class SentenceCount {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File f =new File("C:\\TASKS\\Week 2\\sentenceCount.txt");
		f.createNewFile();
		
		FileReader fr = new FileReader(f);
		BufferedReader br = new BufferedReader(fr);
		
		String str = br.readLine();
		int lineCount = 0;
		int sentenceCount = 0;
		int wordCount = 0;
		int charCount = 0;
		
		while(str!=null) {
			String[] sentence = str.split("[.]");
			sentenceCount += sentence.length;
			
			String[] words = str.split(" ");
			wordCount += words.length;
			
			charCount+= str.length();  
					
			lineCount++;
			System.out.println(str);
			str = br.readLine();
		}
		
		System.out.println("Line count "+lineCount);
		System.out.println("Sentence count "+sentenceCount);
		System.out.println("word count "+wordCount);
		System.out.println("Character count "+charCount);
		
	}

}
