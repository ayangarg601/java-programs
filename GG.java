import java.util.*;
/**
 * Write a description of class GG here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GG
{
    public static void main(String []args)
    {
        Scanner s = new Scanner(System.in);
        Random r = new Random();
        int x,y,z;
        for(;;)
        {
            o.p("Enter 1 for hard, 2 for medium and 3 for easy");
            x = 0;
            y = 0;
            z = s.nextInt();
            switch (z)
            {
                case 1:
                    y = 50000;
                    x ++;
                    break;
                case 2:
                    y = 15000;
                    x ++;
                    break;
                case 3:
                    y = 2000; 
                    x ++;
                    break;
                default :
                    o.p("Error 101!");

            }
            if (x > 0)
            {
                break;
            }
        }
        o.p("Guess the random no. between 1 and "+y + "\nYou have 20 steps");
        int a = r.nextInt(y);
        int b,c = 0;
        for(int i = 19; i>0;i--)
        {

            b = s.nextInt();
            if(b>a)
            {
                o.p("The entered no. is larger");
                o.p(i + " steps are remaining");
            }
            else if (b<a)
            {
                o.p("The entered no. is smaller");
                o.p(i + " steps are remaining");
            }
            else if(b == a)
            {
                o.p("guessed correctly in " + (20 - i) + " steps");
                c++;
                break;
            }
        }
        if(c == 0)
        {
            o.p("You failed to guess the no. in 20 steps");  
        }
    }

}
