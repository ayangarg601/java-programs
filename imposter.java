import java.util.*;
import java.io.*;
import java.security.SecureRandom;

public class imposter {
    SecureRandom r = new SecureRandom();
    Scanner s = new Scanner(System.in);
    int n;
    int play = 0;
    String[] name;

    public static void c() {
        try {
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            // Fallback if run inside a non-terminal console
            for (int i = 0; i < 50; i++)
                System.out.println();
        }
    }

    public void initialise() {

        for (;;) {
            System.out.println("Enter no. of participants");
            n = s.nextInt();
            s.nextLine();
            if (n >= 3) {
                break;
            } else {
                System.out.println("no. of participants must be at least 3, enter again");
            }
        }
        name = new String[n];
        System.out.println("Enter the names of the participants");
        String checker = "";
        for (int i = 0; i < n; i++) {
            for (;;) {
                name[i] = s.nextLine().trim();

                if (name[i].equals("") || name[i].equals("\n") || name[i].equals("\t") || name[i].equals(" ")) {
                    System.out.println("name can't be empty, enter again -");
                    checker = "";
                    continue;
                }
                try {
                    checker += name[i].charAt(0);
                    Integer.parseInt(checker);

                    System.out.println("Sorry name cannot start with a digit");
                } catch (NumberFormatException e) {
                    checker = "";
                    break;
                }
                checker = "";
            }

        }
        c();
    }

    public static void main(String[] args) throws Exception {
        imposter imp = new imposter();
        Scanner sc = new Scanner(new File("words.txt"));
        int Lines = 0;
        while (sc.hasNextLine()) {
            sc.nextLine();
            Lines++;
        }
        sc.close();
        new FileWriter("used.txt").close();
        imp.initialise();

        imp.run(Lines);

        for (;;) {
            System.out.println("Enter 1 to play again, 2 to change players and 0 to exit");
            int in = imp.s.nextInt();
            imp.s.nextLine();
            if (in == 1) {
                imp.run(Lines);
            } else if (in == 2) {
                imp.initialise();
                imp.run(Lines);
            } else if (in == 0) {
                System.exit(0);
            } else {
                System.out.println("Invalid Command, re-enter");
            }
        }
    }

    public void run(int Lines) throws Exception {
        if (play >= Lines) {
            new FileWriter("used.txt").close();
            play = 0;
        }
        int a;
        do {
            a = r.nextInt(Lines);
        } while (isUsed(a));
        markUsed(a);
        play++;
        String sel = choose(a);
        int sep = sel.indexOf(':');
        String cat = sel.substring(0, sep);
        String word = sel.substring(sep + 1);
        int im = r.nextInt(n);
        String poster = name[im];
        for (int i = 0; i < n; i++) {
            System.out.println(name[i]);
            next();
            if (i == im) {
                System.out.println("You are the imposter");
                System.out.println("Category is " + cat);
            } else {
                System.out.println("You are not the imposter");
                System.out.println("Word is " + word);
            }
            next();
            c();
        }
        decide(poster, word, (im + 1));
    }

    public boolean isUsed(int a) throws Exception {
        Scanner sc = new Scanner(new File("used.txt"));
        while (sc.hasNextInt()) {
            if (sc.nextInt() == a) {
                sc.close();
                return true;
            }
        }
        sc.close();
        return false;
    }

    public void markUsed(int a) throws Exception {
        FileWriter fw = new FileWriter("used.txt", true);
        fw.write(a + "\n");
        fw.close();
    }

    public void decide(String poster, String word, int im) {
        System.out.println("Discuss and vote for the imposter");
        System.out.println("Enter name of the person you think is imposter out of");
        print(name);
        int imper = 0;
        String sus = s.nextLine();
        sus = sus.trim();
        int k = 0;
        try {
            imper = Integer.parseInt(sus);
            if (imper == im) {
                System.out.println("imposter loses this round\n" + poster + " was the imposter");
                System.out.println("The word was " + word);
            } else {

                if (imper < 1 || imper > n) {
                    System.out.println("Sorry the name wasnt in the list, enter again...");
                    next();
                    c();
                    decide(poster, word, im);
                    return;
                } else {
                    System.out.println("Imposter wins this round!\n" + poster + " was the real imposter!");
                    System.out.println("The word was " + word);
                }

            }
        } catch (NumberFormatException e) {
            if (sus.equalsIgnoreCase(poster)) {
                System.out.println("imposter loses this round\n" + sus + " was the imposter");
                System.out.println("The word was " + word);
            } else {
                for (int i = 0; i < n; i++) {
                    if (sus.equalsIgnoreCase(name[i])) {
                        k++;
                    }
                }
                if (k == 0) {
                    System.out.println("Sorry the name wasnt in the list, enter again...");
                    next();
                    c();
                    decide(poster, word, im);
                    return;
                } else {
                    System.out.println("Imposter wins this round!\n" + poster + " was the real imposter!");
                    System.out.println("The word was " + word);
                }

            }
        }

        next();
        c();
    }

    public void next() {
        System.out.print("press enter to continue...");
        s.nextLine();
    }

    public static void print(String[] c) {
        for (int i = 0; i < c.length; i++) {

            System.out.println((i + 1) + ". " + c[i]);
        }
    }

    public String choose(int a) throws Exception {
        Scanner sc = new Scanner(new File("words.txt"));
        for (int i = 0; i < a; i++) {
            sc.nextLine();
        }

        String s = sc.nextLine();
        sc.close();
        return s;
    }
}