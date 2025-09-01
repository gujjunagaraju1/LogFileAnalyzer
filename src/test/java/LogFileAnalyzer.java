import java.io.*;
import java.util.Scanner;

public class LogFileAnalyzer {
    public static void main(String[] args) throws IOException {
        int count=0;
        File file = new File("src/main/resources/test_log.txt");
        FileWriter writer=new FileWriter("src/main/resources/out_log.txt");

        if(file.exists()){
            Scanner sc=new Scanner(file);
            while(sc.hasNextLine()){
                String line=sc.nextLine();
                if(line.startsWith("ERROR")){
                    count++;
                    writer.write(line+"\n");

                }
            }
            writer.close();
            System.out.println(count);
        }
        else{
            System.out.println("Path Does Not Exist");
        }
    }
}
