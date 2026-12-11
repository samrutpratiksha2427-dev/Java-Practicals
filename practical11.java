
import java.io.*;

class FileIO {
    public static void main(String[] args) {
        try {
            // 1. Create file
            File f = new File("demo.txt");

            if (f.createNewFile())
                System.out.println("File created");
            else
                System.out.println("File already exists");

            // 2. Write data
            FileWriter fw = new FileWriter(f);
            fw.write("Hello Java");
            fw.close();
            System.out.println("Data written");

            // 3. Append data
            FileWriter fw2 = new FileWriter(f, true);
            fw2.write("\nWelcome to File Handling");
            fw2.close();
            System.out.println("Data appended");

            // 4. Read data
            FileReader fr = new FileReader(f);
            int ch;

            System.out.println("\nFile Content:");
            while ((ch = fr.read()) != -1) {
                System.out.print((char) ch);
            }
            fr.close();

            // 5. Check file information
            System.out.println("\n\nFile Name: " + f.getName());
            System.out.println("File Exists: " + f.exists());
            System.out.println("File Size: " + f.length());
            System.out.println("File Path: " + f.getAbsolutePath());

            // 6. Delete file
            if (f.delete())
                System.out.println("File deleted");
            else
                System.out.println("File not deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
