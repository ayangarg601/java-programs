
import java.io.*;
import java.util.*;

public class Server
{

    static File f;
    static File u;
    static File q;
    static File fx;
    static String abc;
    public static void main(String []args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(System.in);
        Server ob = new Server();

        while(1>0)
        {
            o.p("Enter 1 to create account, 2 to retrieve data, 3 to change password/data,\n4 to delete account and 0 to exit");
            int ctr = sc.nextInt();
            switch (ctr)
            {
                case 1:
                    o.p("Enter to store data");
                    String s = br.readLine();
                    int j,i = s.length();
                    o.p("Enter Username");
                    abc = br.readLine();
                    f = new File(abc + " f.txt");
                    u = new File(abc + " n.txt");
                    q = new File(abc + " p.txt");
                    fx = new File(abc + " d.txt");//(try  catch)
                    try
                    {
                        FileReader t = new FileReader(abc + " n.txt");

                        int e = t.read();
                        t.close();
                        if(e == -1)
                        {
                            for(;;)
                            {
                                String b;
                                o.p("Enter password");
                                for(;;)
                                {
                                    b = br.readLine();
                                    if(b.equals(""))
                                    {
                                        System.out.println("Error 238!!\nInvalid Password, Enter Again");

                                    }
                                    else
                                    {
                                        break;
                                    }
                                }
                                o.p("Re-Enter password");
                                String st = br.readLine();
                                if(b.equals(st))
                                {
                                    s = encryption.encrypt(s);
                                    b = encryption.encrypt(b); 
                                    i = s.length();        
                                    j = b.length();    

                                    ob.create(s,b,i,j);
                                    break;
                                }
                                else
                                {
                                    o.p("Error 214!!\npassword not matching, try again");
                                }
                            }
                        }
                        else 
                        {
                            System.out.println("Error 596!!\nUsername Already exists");
                            System.exit(0);
                        }
                    }
                    catch(IOException e)
                    {
                        for(;;)
                        {
                            String b;
                            o.p("Enter password");
                            for(;;)
                            {
                                b = br.readLine();
                                if(b.equals(""))
                                {
                                    System.out.println("Error 238!!\nInvalid Password, Enter Again");

                                }
                                else
                                {
                                    break;
                                }
                            }
                            o.p("Re-Enter password");
                            String st = br.readLine();
                            if(b.equals(st))
                            {
                                s = encryption.encrypt(s);
                                b = encryption.encrypt(b);
                                i = s.length();       
                                j = b.length();  

                                ob.create(s,b,i,j);
                                break;
                            }
                            else
                            {
                                o.p("Error 214!!\npassword not matching, try again");
                            }
                        }
                    }
                    break;
                case 2:
                    o.p("Enter Username");
                    String bc = br.readLine();
                    o.p("Enter password to recieve your data");
                    String z = br.readLine();
                    ob.pass(z,bc);
                    break;
                case 3:
                    o.p("Enter Username");
                    bc = br.readLine();
                    o.p("Enter password to change Either password or data");
                    z = br.readLine();
                    ob.passe(z,bc);
                    break;
                case 4:
                    o.p("Enter Username");
                    bc = br.readLine();
                    o.p("Enter password to Delete your Account");
                    z = br.readLine();
                    ob.passd(z,bc);
                    break;
                case 0:
                    o.p("Exiting");
                    System.exit(0);
                default :
                    o.p("Error 101!");

            }
        }
    }

    void create(String s,String b,int i,int j)
    {
        try
        {

            FileWriter wr = new FileWriter(abc + " n.txt");
            FileReader re = new FileReader(abc + " n.txt");

            FileWriter w = new FileWriter(abc + " f.txt");
            FileReader r = new FileReader(abc + " f.txt");

            FileWriter v = new FileWriter(abc + " p.txt");
            FileReader t = new FileReader(abc + " p.txt");

            FileWriter wx = new FileWriter(abc + " d.txt");
            FileReader rx = new FileReader(abc + " d.txt");
            char ch = (char)j;
            char ca = (char)i;

            v.write(b);
            v.close();
            w.write(s);
            w.close();
            wr.write(j);
            wr.close();
            wx.write(i);
            wx.close();
            re.close();
            r.close();
            t.close();
            rx.close();
            System.out.println("Account created successfully!");
        }
        catch(IOException e)
        {
            System.out.println("Error 420!!\nInvalid Username\n" + abc + " is not a valid username, Enter new username");
            e.printStackTrace();
        }
    }

    void change(char ch,char ca,String bc)
    {
        try{
            FileWriter v = new FileWriter(bc + " p.txt");

            FileWriter wr = new FileWriter(bc + " n.txt");//was abc

            int j;
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            for(;;)
            {

                o.p("Enter new password");
                String b = br.readLine();
                o.p("Re-Enter new password");
                String st = br.readLine();
                if(b.equals(st))
                {
                    b = encryption.encrypt(b);
                    j = b.length();
                    v.write(b);
                    v.close();
                    wr.write(j);
                    wr.close();
                    o.p("Password Updated Successfully!");
                    break;
                }
                else
                {
                    o.p("Error 214!!\npassword not matching, try again");
                }
            }
        } 
        catch(IOException e)
        {
            System.out.println("Error 420!!\nInvalid Username\n" + bc + " is not a valid username, Enter new username");
            e.printStackTrace();
        }
    }

    void changed(char ch,char ca,String bc)
    {
        try{
            FileWriter w = new FileWriter(bc + " f.txt");

            FileWriter wx = new FileWriter(bc + " d.txt");//was abc

            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            o.p("Enter to store new data");
            String s = br.readLine();
            s = encryption.encrypt(s);
            int i = s.length();
            w.write(s);
            w.close();
            wx.write(i);
            wx.close();
            o.p("Data Updated Successfully!");
        }
        catch(IOException e)
        {
            System.out.println("Error 420!!\nInvalid Username\n" + bc + " is not a valid username, Enter new username");//was abc
            e.printStackTrace();
        }
    }

    void passe(String z,String bc)
    {
        try
        {

            FileReader re = new FileReader(bc + " n.txt");

            FileReader r = new FileReader(bc + " f.txt");

            FileReader t = new FileReader(bc + " p.txt");

            FileReader rx = new FileReader(bc + " d.txt");

            Scanner s = new Scanner(System.in);

            Server ob = new Server();

            char c,d,ch=0,ca=0;

            int e,l;
            int xy,xz;
            xy = re.read();
            xz = rx.read();
            String x = "";
            String a = "";
            for(int k = 0;k<(xy);k++)
            {
                e = t.read();
                c = (char)e;
                x = x + c;
            }
            if(x.equals(""))
            {
                System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
                System.exit(0);
            }
            x = encryption.decrypt(x);
            re.close();
            r.close();
            t.close();
            rx.close();
            boolean m = z.equals(x);

            if(m)
            {
                for(;;)
                {
                    System.out.println("Enter 1 to change password, 2 to change data");
                    int v = s.nextInt();
                    if (v==1)
                    {
                        ch = 'p';
                        ca = 'n';
                        ob.change(ch,ca,bc);
                        break;

                    }
                    else if (v == 2)
                    {
                        ch = 'f';
                        ca = 'd';
                        ob.changed(ch,ca,bc);
                        break;

                    }
                    else
                    {
                        System.out.println("Wrong input, enter again");
                    }

                }
            }
            else
            {
                System.out.println("Wrong password\n----Locking----");
                System.exit(1);
            }
        }
        catch(IOException e)
        {
            System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
            e.printStackTrace();
        }
    }

    void passd(String z,String bc)
    {
        try
        {

            FileReader re = new FileReader(bc + " n.txt");

            FileReader r = new FileReader(bc + " f.txt");

            FileReader t = new FileReader(bc + " p.txt");

            FileReader rx = new FileReader(bc + " d.txt");

            char c,d;

            int e,l;
            int xy,xz;
            xy = re.read();
            xz = rx.read();
            String x = "";
            String a = "";
            for(int k = 0;k<(xy);k++)
            {
                e = t.read();
                c = (char)e;
                x = x + c;
            }
            if(x.equals(""))
            {
                System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
                System.exit(0);
            }
            x = encryption.decrypt(x);
            boolean m = z.equals(x);
            re.close();
            r.close();
            rx.close();
            t.close();
            if(m)
            {
                f = new File(bc + " n.txt");
                u = new File(bc + " f.txt");
                q = new File(bc + " p.txt");
                fx = new File(bc + " d.txt");
                if (f.delete()&&u.delete()&&q.delete()&&fx.delete()) {
                    System.out.println("Account Deleted Successfully");
                }
                else {
                    System.out.println("Deleted Account Successfully");
                    FileWriter rt = new FileWriter(bc + " n.txt");

                    FileWriter rs= new FileWriter(bc + " f.txt");

                    FileWriter tp = new FileWriter(bc + " p.txt");

                    FileWriter rz = new FileWriter(bc + " d.txt");

                }
            }
            else
            {
                System.out.println("Wrong password\n----Locking----");
                System.exit(1);
            }
        }
        catch(IOException e)
        {
            System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
            e.printStackTrace();
        }
    }

    void pass(String z,String bc)
    {
        try
        {

            FileReader re = new FileReader(bc + " n.txt");

            FileReader r = new FileReader(bc + " f.txt");

            FileReader t = new FileReader(bc + " p.txt");

            FileReader rx = new FileReader(bc + " d.txt");

            char c,d;

            int e,l;
            int xy,xz;
            xy = re.read();
            xz = rx.read();
            String x = "";
            String a = "";
            for(int k = 0;k<(xy);k++)
            {
                e = t.read();
                c = (char)e;
                x = x + c;
            }
            if(x.equals(""))
            {
                System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
                System.exit(0);
            }
            x = encryption.decrypt(x);
            boolean m = z.equals(x);

            if(m)
            {
                System.out.println("Successfully logged in!\nYour data is :-");
                for(int n = 0;n<(xz);n++)
                {
                    l = r.read();
                    d = (char)l;
                    a = a + d;
                }
                a = encryption.decrypt(a);
                System.out.println (a);
            }
            else
            {
                System.out.println("Wrong password\n----Locking----");
                System.exit(1);
            }
            re.close();
            r.close();
            rx.close();
            t.close();
        }
        catch(IOException e)
        {
            System.out.println("Error 412!!\nUsername does not exist\nCreate account before logging in");
            e.printStackTrace();
        }
    }
}
