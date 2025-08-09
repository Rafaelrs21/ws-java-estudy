package fileJava;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileBufferWriter {

    public static void main(String[] args){

        String[] lines = new String[] {"Boa", "Sucesso", "Glória"};
        String path = "/home/rafael/ws-java/out.txt";
        // o parâmetro true evita de recriar o arquivo
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) {
            for(String line : lines){
                bw.write(line);
                bw.newLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}