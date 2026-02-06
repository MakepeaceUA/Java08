void main() {
    Scanner consoleScanner = new Scanner(System.in);

    System.out.println("Введите путь к файлу:");
    String filePath = consoleScanner.nextLine();

    if (filePath.startsWith("\"") && filePath.endsWith("\""))
    {
        filePath = filePath.substring(1, filePath.length() - 1);
    }

    System.out.println("Введите слово для поиска:");
    String searchWord = consoleScanner.nextLine();

    System.out.println("Введите слово для замены:");
    String replaceWord = consoleScanner.nextLine();

    try
    {
        File file = new File(filePath);
        Scanner fileScanner = new Scanner(file);

        StringBuilder content = new StringBuilder();

        while (fileScanner.hasNextLine())
        {
            content.append(fileScanner.nextLine()).append("\n");
        }
        fileScanner.close();

        String text = content.toString();

        int count = 0;
        int index = 0;

        while ((index = text.indexOf(searchWord, index)) != -1)
        {
            count++;
            index += searchWord.length();
        }

        text = text.replace(searchWord, replaceWord);

        FileWriter writer = new FileWriter(file);
        writer.write(text);
        writer.close();

        System.out.println("Количество замен: " + count);
    }
    catch (IOException e)
    {
        System.err.println("Ошибка.");
    }

    consoleScanner.close();
}