void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Введите путь к файлу:");
    String filePath = scanner.nextLine().trim();

    if (filePath.startsWith("\"") && filePath.endsWith("\""))
    {
        filePath = filePath.substring(1, filePath.length() - 1);
    }

    System.out.println("Введите слово для поиска:");
    String word = scanner.nextLine();

    int count = 0;

    try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(filePath)))) {

        String line;

        while ((line = br.readLine()) != null)
        {

            String lowerLine = line.toLowerCase();
            String lowerWord = word.toLowerCase();

            int index = 0;

            while ((index = lowerLine.indexOf(lowerWord, index)) != -1)
            {
                count++;
                index += lowerWord.length();
            }
        }

        System.out.println("Слово встречается: " + count + " раз(а)");
    }
    catch (IOException e)
    {
        System.err.println("Ошибка");
    }

    scanner.close();
}