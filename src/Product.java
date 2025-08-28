import java.util.Collection;
import java.util.Objects;

public abstract class Product {
    protected String name;
    // Другие поля...

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;

        Product other = (Product) obj;
        return name.equals(other.name); // сравнение имен
    }

    @Override
    public int hashCode() {
        return Objects.hash(name); // хэш-код основан на имени
    }

    public Collection<Object> getName() {
        return null;
    }

}
