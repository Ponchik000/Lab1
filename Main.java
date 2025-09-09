
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Main{
    public static void main(String[] args) {
        LocalDate T= LocalDate.now();
        LocalDate NY=LocalDate.of(T.getYear()+1,1,1);
        long Days=ChronoUnit.DAYS.between(T,NY);
        System.out.println("Количество дней до НГ: "+Days);

    }

}
