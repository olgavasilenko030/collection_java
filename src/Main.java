
void main() {
    /*
    //Задача 1
    String text = "Programming is the process of creating and modifying computer programs. \n" +
            "Programming is based on the use of programming languages and programming tools.";

    Map<String, Integer> wordCounts = new HashMap<>();
    Pattern pattern = Pattern.compile("\\b\\w+\\b");
    Matcher matcher = pattern.matcher(text.toLowerCase());

    while (matcher.find()) {
        String word = matcher.group();
        wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
    }
    Set<String> uniqWords = new TreeSet<>(wordCounts.keySet());

    System.out.println("\nСписок уникальных слов:");
    for (String word : uniqWords) {
        System.out.println(word + ": " + wordCounts.get(word) + " раз(а)");
    }
    System.out.println("\nОбщее количество уникальных слов: " + uniqWords.size());
*/
    Storage<String> storage = new Storage<>();
    storage.add("Вилка");
    storage.add("Ложка");
    storage.add("Нож");
    storage.add("Вилка");

    storage.remove("Вилка");

    System.out.println(storage.statistics());
    System.out.println(storage.history);
    
}
