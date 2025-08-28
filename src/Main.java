
public static void main(String[] args) {
    SearchEngine engine = new SearchEngine();
    engine.addItem(new Article(" Красная заметка "));
    engine.addItem(new Article("Длинная статья с подробностями"));
    engine.addItem(new Article("Средняя статья"));

    System.out.println(engine.search("стат"));
}

