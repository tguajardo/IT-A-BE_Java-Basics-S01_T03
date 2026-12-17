package cat.itacademy.s01.t03.level1;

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
    
}
