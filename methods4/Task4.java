package methods4;
import java.io.File;
import java.util.Scanner;


public class Task4 {
    public static long calculateDirectorySize(File directory) {
        long totalSize = 0;

        File[] files = directory.listFiles();
        if (files == null) {
            return 0;
        }
        for (File file : files) {
            if (file.isFile()) {
                totalSize += file.length();
            } else if (file.isDirectory()) {
                totalSize += calculateDirectorySize(file);
                }
            }
        

        return totalSize;
    }
    public static void displayDirectorySizes(File directory, int level) {
       long size = calculateDirectorySize(directory);
       for (int i = 0; i < level; i++) {
           System.out.print("  ");
       }
       System.out.println(directory.getName() + ":");
       displaySize(size);
       File[] files = directory.listFiles();
         if (files == null) {
              return;
         }
        for (File file : files) {
            if (file.isDirectory()) {
                displayDirectorySizes(file, level + 1);
            }
    }
}

    public static void displaySize(long bytes) {
       
        double kb = bytes / 1024.0;
        double mb = kb / 1024.0;

        System.out.printf(" %2f MB | %2f KB | %d bytes%n", mb, kb, bytes);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the directory path: ");
        String path = scanner.nextLine();

        File directory = new File(path);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Error: Directory does not exist.");
            
        } else {
            long totalSize = calculateDirectorySize(directory);
            System.out.println("\nTotal directory size: ");
            displaySize(totalSize);
            System.out.println("\nIndividual directory sizes:");
            displayDirectorySizes(directory, 0);
        }

        

        scanner.close();
    }
}