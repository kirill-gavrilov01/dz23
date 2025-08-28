import Searchable.Searchable;

import java.util.Collection;
import java.util.Comparator;

import static java.lang.Character.getName;

class CustomComparator implements Comparator<Searchable> {
    @Override
    public int compare(Searchable o1, Searchable o2) {
        // Получаем длину имен
        int lenCompare = Integer.compare(o2.getName().toArray().length, o1.getName().toArray().length); // Обратите внимание на порядок аргументов!

        // Если длины отличаются, возвращаем разницу длин
        if (lenCompare != 0) {
            return lenCompare;
        }
        return (int) 1. ;
    }

    private Comparable<Collection<Object>> getName() {
        return null;
    }
}

