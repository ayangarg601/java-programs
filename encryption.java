import java.util.*;
//spiral route cipher
public class encryption
{
    private static int check(int n)
    {
        int i;
        for(i = 1;i*i<n;i++);
        return i;
    }

    public static String encrypt(String s)
    {
        int n = s.length();
        int x = check(n);
        int rows = n/x;
        char[][] c = new char[x][x];
        int k = 0;
        for (int i=0;i<x;i++)
        {
            for(int j = 0;j<x;j++)
            {
                if(k<n)
                {
                    c[i][j] = s.charAt(k);
                }
                else
                {
                    c[i][j] = '\0';
                }
                k++;
            }
        }
        String a = "";
        a += c[0][0];
        c[0][0]='\u001F';
        int b = 0;
        int q = 0;
        for (int i = 0;i<2*x-1; i++)
        {
            if(i%4==0)
            {
                b++;
                try
                {
                    for(int j = b;j<x;j++)
                    {
                        if (c[q][j] =='\u001F')
                        {
                            break;
                        }
                        a += c[q][j];
                        c[q][j] = '\u001F';
                        b = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==1)
            {
                q++;
                try
                {
                    for(int j = q;j<x;j++)
                    {
                        if (c[j][b] =='\u001F')
                        {
                            break;
                        }
                        a += c[j][b];
                        c[j][b] = '\u001F';
                        q = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==2)
            {
                b--;
                try
                {
                    for(int j = b;j>=0;j--)
                    {
                        if (c[q][j] =='\u001F')
                        {
                            break;
                        }
                        a += c[q][j];
                        c[q][j] = '\u001F';
                        b = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==3)
            {
                q--;
                try
                {
                    for(int j = q;j>=0;j--)
                    {
                        if (c[j][b] =='\u001F')
                        {
                            break;
                        }
                        a += c[j][b];
                        c[j][b] = '\u001F';
                        q = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }

        }

        return a;
    }
    /*# here */
    /** here */
    /* here  */
    public static String decrypt(String a)
    {
        int x = (int)Math.sqrt(a.length());
        char c[][] = new char[x][x];
        int b = 0;
        int q = 0;
        for (int i = 0; i < c.length; i++) {
            for (int j = 0; j < c[i].length; j++) {
                c[i][j] = '\u001F';
            }
        }
        int k =0;
        String s = "";
        c[0][0] = a.charAt(0);
        for (int i = 0;i<2*x-1; i++)
        {
            if(i%4==0)
            {
                b++;
                try
                {
                    for(int j = b;j<x;j++)
                    {

                        if (c[q][j] !='\u001F')
                        {
                            break;
                        }
                        k++;
                        c[q][j] = a.charAt(k);
                        b = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==1)
            {
                q++;
                try
                {
                    for(int j = q;j<x;j++)
                    {

                        if (c[j][b] !='\u001F')
                        {
                            break;
                        }
                        k++;
                        c[j][b] = a.charAt(k);
                        q = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==2)
            {
                b--;
                try
                {
                    for(int j = b;j>=0;j--)
                    {

                        if (c[q][j] !='\u001F')
                        {
                            break;
                        }
                        k++;
                        c[q][j] = a.charAt(k);
                        b = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }
            else if(i%4==3)
            {
                q--;
                try
                {
                    for(int j = q;j>=0;j--)
                    {

                        if (c[j][b] !='\u001F')
                        {
                            break;
                        }
                        k++;
                        c[j][b] = a.charAt(k);
                        q = j;
                    }
                }
                catch(java.lang.ArrayIndexOutOfBoundsException e)
                {
                    continue;
                }
            }

        }

        for (int i=0;i<x;i++)
        {
            for(int j = 0;j<x;j++)
            {
                s  += c[i][j];
            }
        }
        s = s.replace("\0","");
        return s;
    }

}