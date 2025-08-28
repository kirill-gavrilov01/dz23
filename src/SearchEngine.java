import java.util.*;

public class SearchEngine {
    private final Set<Article> items = new HashSet<>();

    public void addItem(Article item) {
        items.add(item);
    }

    public Set<Article> search(String keyword) {
        Set<Article> result = new TreeSet<Article>((Collection<? extends Article>) new CustomComparator());
        for (Article item : items) {
            if (item.getName().contains(keyword)) {
                result.add(item);
            }
        }
        return result;
    }
}

