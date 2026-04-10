
/**
 * Escreva uma descrição da classe zodiacAnalizer aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
import java.util.Scanner;
public class zodiacAnalizer
{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);

        int year, month, day, totalD;
        boolean check, bissexto = false;

        System.out.println("\fInforme o dia de seu nascimento");
        day = in.nextInt();
        System.out.println("Informe o mes de seu nascimento");
        month = in.nextInt();
        System.out.println("Informe o ano de seu nascimento");
        year = in.nextInt();

        check = birthdayCheck(day, month);

        totalD = days(day, month, bissexto);
        
        if (check == true){
            System.out.println("Parabens!!!");
        } else if(day < 8 && month == 4 || month < 4){
            System.out.println("Se passaram " + totalD + "dias do seu aniversario");
        } else {
            System.out.println("Faltam " + totalD + "dias para seu aniversario");
        }

        
    }

    public static boolean birthdayCheck(int d,int m){
        boolean birthday;
        if(d == 8 && m == 4){
            birthday = true;
        } else {
            birthday = false;
        }
        return birthday;
    }

    public static int days(int d, int m, boolean bissexto){
        int days = 0;
        int passed = 0;
        int i = 0;
        if (bissexto == false){
            switch(m){
                case 1:
                    i += 31 - d;
                    break;
                case 2:
                    i += 59 - d;
                    break;
                case 3: 
                    i += 90 - d;
                    break;
                case 4: 
                    i += 98 - d;
                    break;

            }
        } else {
            switch(m){
                case 1:
                    i += 31 - d;
                    break;
                case 2:
                    i += 60 - d;
                    break;
                case 3: 
                    i += 91 - d;
                    break;
                case 4: 
                    i += 99 - d;
                    break;
            }
        }
        if (d > 8 && m <= 4 || m < 4){
            for(int f = i; f < 98; f++){
                days = f;
            }
            passed = days;
        } else {
            days += 0;
        }
        return days;
    }
}
