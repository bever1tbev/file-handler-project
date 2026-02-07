package org.bever1tbev;


import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.util.List;
import java.util.LinkedList;
import java.util.Arrays;


import org.apache.commons.io.FileUtils;

/**
 * Hello world!
 *
 */
public class FileHandler 
{
    public static void main( String[] args )
    {   
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Please Enter the File Path:");
        String filePath = "";
        try{
            filePath = br.readLine();
            br.close();
        }catch(IOException e){
            System.out.println(e);
        }
        if (!filePath.isBlank()){
            FileHandler.removeDuplicates(filePath);
            FileHandler.sortByYear(filePath);
        }
    }

    public static void removeDuplicates(String filePath){
        //for sample library use FileUtils.listFilesAndDirs
        //Change variables below
        File directory = new File(filePath);
        String[] splitPath = directory.getName().split("\\\\");
        String splitBy = splitPath[splitPath.length-1];

        List<File> dir1 = new LinkedList<File>(Arrays.asList(directory.listFiles()));
        List<File> dir2 = new LinkedList<File>(Arrays.asList(directory.listFiles()));

        try {
            for (File current1 : dir1){
                List<File> forRemoval = new LinkedList<>();
                for (File current2 : dir2){
                    if (!current1.isDirectory() && !current2.isDirectory() && !current1.toString().equals(current2.toString()) && FileUtils.contentEquals(current1, current2) && current1.toString().length() > current2.toString().length()){
                        System.out.println(current1.toString().split(splitBy)[1]);
                        current1.delete();
                    } else if (!current1.isDirectory() && !current2.isDirectory() && !current1.toString().equals(current2.toString()) && FileUtils.contentEquals(current1, current2) && current1.toString().length() <= current2.toString().length()){
                        System.out.println(current2.toString().split(splitBy)[1]);
                        forRemoval.add(current2);
                        current2.delete();
                    }
                }
                for (File forRemove : forRemoval) dir2.remove(forRemove);
                dir2.remove(current1);
            }
        }catch(Exception e){
            System.err.println(e.toString());
        }
        
        System.out.println( "SCAN COMPLETE");
    }

    public static void sortByYear(String filePath){
        File directory = new File(filePath);

        List<File> dir = new LinkedList<File>(Arrays.asList(directory.listFiles()));

        try {
            for (File current : dir){
                if (current.isDirectory()) continue;
                String year = Files.getAttribute(current.toPath(), "creationTime").toString().split("-")[0];
                File yearDir = new File(directory.getPath() + "\\" + year);
                if (!yearDir.isDirectory()){
                    yearDir.mkdir();
                }
                FileUtils.moveFileToDirectory(current, yearDir, false);
            }
        }catch(Exception e){
            System.err.println(e);
        }
        
        System.out.println( "SORT COMPLETE");

    }
}
