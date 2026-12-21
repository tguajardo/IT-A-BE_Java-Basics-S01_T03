package cat.itacademy.s01.t03.level1.exercise1;

import java.util.Objects;

public class Month {
    private String month;

    public Month(String month){
        this.month = month;
    }

    public String getMonth() {
        return month;
    }

    @Override
    public String toString() {
        return "Month='" + month + '\'';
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
