package fileJava;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class FileScan {

    public static void main(String[] args){

        File file = new File("/home/rafael/ws-java/in.txt");
        Scanner sc = null;

        try {
            sc = new Scanner(file);
            while (sc.hasNext()){
                System.out.println(sc.nextLine());
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch(IOException e) {
            System.out.println("Erro: " + e.getMessage() );
        }
        finally {
            if (sc != null){
                sc.close();
            }
        }
    }
}
