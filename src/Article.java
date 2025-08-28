public class Article extends Product {
    private String content;

    public Article(String s) {

    }
    // Другие поля...

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        return super.getClass().isInstance(obj); // проверяем наследование
    }

    @Override
    public int hashCode() {
        return super.hashCode(); // используется реализация из родительского класса
    }
}
