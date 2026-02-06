void main() {
    Scanner consoleScanner = new Scanner(System.in);

    System.out.println("Введите путь к файлу:");
    String filePath = consoleScanner.nextLine();

    if (filePath.startsWith("\"") && filePath.endsWith("\""))
    {
        filePath = filePath.substring(1, filePath.length() - 1);
    }

    System.out.println("Введите запрещённые слова через пробел:");
    String[] badWords = consoleScanner.nextLine().split(" ");

    try {
        File file = new File(filePath);
        Scanner fileScanner = new Scanner(file);

        StringBuilder content = new StringBuilder();
        while (fileScanner.hasNextLine())
        {
            content.append(fileScanner.nextLine()).append("\n");
        }
        fileScanner.close();

        String text = content.toString();
        String lowerText = text.toLowerCase();

        int[] counts = new int[badWords.length];
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length();)
        {
            boolean replaced = false;

            for (int w = 0; w < badWords.length; w++)
            {
                String bad = badWords[w];
                String badLower = bad.toLowerCase();

                if (i + bad.length() <= text.length() &&
                        lowerText.substring(i, i + bad.length()).equals(badLower))
                {

                    result.append("....");
                    counts[w]++;
                    i += bad.length();
                    replaced = true;
                    break;
                }
            }

            if (!replaced)
            {
                result.append(text.charAt(i));
                i++;
            }
        }

        FileWriter writer = new FileWriter(file);
        writer.write(result.toString());
        writer.close();

        int total = 0;
        System.out.println("Отчёт:");
        for (int i = 0; i < badWords.length; i++)
        {
            System.out.println(badWords[i] + " — " + counts[i]);
            total += counts[i];
        }
        System.out.println("Всего заменено: " + total);

    }
    catch (IOException e)
    {
        System.err.println("Ошибка работы с файлом");
    }

    consoleScanner.close();
}