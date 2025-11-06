import java.util.Scanner;

public class Main {
    public static void main (String[] args){


        Scanner scanner = new Scanner(System.in);
        System.out.println("окуу планы кунун жазын:- манисин англисче жаз (monday) ");
        String infoDay = scanner.nextLine().toUpperCase();

        DayOfWeek dayOfWeek = DayOfWeek.valueOf(infoDay);

        switch (dayOfWeek){
            case MONDAY ->{
                System.out.println(dayOfWeek.getKyrgyzName()+"куну Java 20 lessions (Теоория) +English");
                break;
            }
            case TUESDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну Java 20 sessions (Практика)");
                break;
            }
            case WEDNESDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну Java 20 lessions (Теоория)");
                break;
            }
            case THURSDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну Java 20 sessions (Практика)");
                break;
            }
            case FRIDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну Java 20 lessions (Теоория)");
                break;
            }
            case SATURDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну вышадной ");
                break;
            }
            case SUNDAY -> {
                System.out.println(dayOfWeek.getKyrgyzName()+"Куну вышадной ");
                break;
            }
        }

    }
}