package IO;

import java.io.FileReader;

public class FileReaderEx 
{

	public static void main(String[] args)
	{
		try
		{
			FileReader fread = new FileReader("D:\\HELLO.txt");
			int i = 0;
			while((i=fread.read())!=-1)
				
			{	
				System.out.print((char)i);
			
			}
			fread.close();
		}
			catch(Exception e)
		{
				System.out.println(e);
		}

	}

}
