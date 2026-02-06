import java.io.IOException;
import java.util.Scanner;
import java.io.*;

public class Main {
    public static void main(String[] args) {

        Scanner consoleScanner = new Scanner(System.in);

        System.out.println("Введите путь к файлу:");
        String filePath = consoleScanner.nextLine();

        if (filePath.startsWith("\"") && filePath.endsWith("\""))
        {
            filePath = filePath.substring(1, filePath.length() - 1);
        }

        try
        {
            File file = new File(filePath);
            Scanner fileScanner = new Scanner(file);

            System.out.println("Содержимое файла:");

            while (fileScanner.hasNextLine())
            {
                System.out.println(fileScanner.nextLine());
            }

            fileScanner.close();
        }
        catch (IOException e)
        {
            System.err.println("Ошибка");
        }

        consoleScanner.close();
    }
}