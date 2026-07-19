package assignment;

import java.nio.file.Paths;

import org.json.JSONObject;

import java.nio.file.Files;
// import java.nio.file.Path;

public class Main{
    public static void main(String[] args) throws Exception {
        System.out.println("Hello world!");

        System.out.println(Paths.get("Main.java").toString());
        
        String content = Files.readString(Paths.get("data/findme.json"));

        JSONObject jsonContent = new JSONObject(content);

        System.out.print(content);
        System.out.println();
        System.out.print(jsonContent.toString(4));
    }
}