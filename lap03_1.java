/*
Create a java application called FileIOExample. The application should read all required information from two
input files file1.txt and file2.txt, concatenate the information, and write the output to a single output file
file1file2.txt. The first file (file1.txt) contains a list of First names, and the second file (file2.txt) contains a list of
Last names. Note that both input files have the same number of lines. After writing to the output file, you need to
display the occurrences of each letter in both files. Note that letters are case-insensitive.
In this task, you will do the following:
-Read the first name from the first input file and the last name from the second input file -
Concatenate the first name and last name and write it on a single line to the output file. -Display
the number of occurrences of each letter in the output file in alphabetic order.
Note that you have to create those two input text files and name the first file1 and the second file2. The figure
below shows an example of who the files look.
file1.txt
Arwa
Amal
Ali
file2.txt
AlGhamdi
AlOmari
AlHarbi
• At the end of your application the output file should contain the following:
file1-file2.txt
Arwa AlGhamdi
Amal AlOmari
Ali AlHarbi
• Here is a sample run:
 */


import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;

public class lap03_1 {

   
    public static void main(String[] args) throws Exception {
       
        File writer= new File("file3.txt");
        PrintWriter write=new PrintWriter(writer);
        
        
        
       
       File inputfile1= new File ("file1.txt");
       if(inputfile1.exists()){
           System.out.println("Reading from file:"+ inputfile1.getName() +"that exist is"+ inputfile1.getAbsolutePath());
                  
       }
       else{
           System.out.println("The file does not exist");
           System.out.println("the file :"+ inputfile1.getName()+"does not exist in"+inputfile1.getAbsolutePath());
       }
       
       
       File inputfile2=new File("file2.txt");
       if(inputfile2.exists()){
       System.out.println("Reading from file:"+ inputfile2.getName() +"that exist is"+ inputfile2.getAbsolutePath());
       
       }
       else{
           System.out.println("The file does not exist");
           System.out.println("the file :"+ inputfile2.getName()+"does not exist in"+inputfile2.getAbsolutePath());
        
    }
       
       
        Scanner s=new Scanner(inputfile1);
        Scanner s2=new Scanner(inputfile2);
        int[]c= new int[26];

        while(s.hasNext()&& s2.hasNext()){
            String wholename=s.next()+" "+s2.next();
            write.println(wholename);
            
            
            for(int i =0;i<wholename.length();i++){
            char cc= wholename.toUpperCase().charAt(i);
            if(cc!=' '){
                c[cc-'A']++;
            }
            
       
       
       
           
                   
       }
       
}
        write.flush();
        
        for(int i=0;i< c.length;i++){
            System.out.printf("Letter %c appeared %d times\n",'A'+i,c[i]);
            
            
            
        }
        s.close();
        s2.close();
        write.close();
}
}

