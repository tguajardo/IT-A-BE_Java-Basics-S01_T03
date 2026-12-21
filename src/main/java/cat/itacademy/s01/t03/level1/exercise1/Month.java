package cat.itacademy.s01.t03.level1.exercise1;

import java.util.Objects;

public class Month {
    private final String name;

    public Month(String name) {
        this.name = name;
    }

    public String getMonth() {
        return name;
    }

    @Override
    public String toString() {
        return "Month='" + name + '\'';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Month month1 = (Month) o;
        return Objects.equals(getMonth(), month1.getMonth());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getMonth());
    }
}
