import java.util.Scanner;

public class kmp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String:\t");
        String s = sc.nextLine();

        System.out.print("Enter the Pattern:\t");
        String p = sc.nextLine();

        int[] pi_table = new int[p.length()];
        pi_table[0] = 0;
        int j = 0, i = 1;
        while (i < p.length()) {
            if (p.charAt(i) == p.charAt(j)) {
                pi_table[i] = j + 1;
                i++;
                j++;
            } else {
                if (j == 0) {
                    pi_table[i] = 0;
                    i++;
                } else {
                    j = pi_table[j - 1];
                }
            }
        }

        // for (int k : pi_table) {
        // System.out.println(k);
        // }

        i = 0;
        while (i < s.length()) {
            if (j == p.length()) {
                System.out.println("Found at\t" + (i - j));
                System.exit(0);
            }

            if (s.charAt(i) == p.charAt(j)) {
                i++;
                j++;
            } else {
                if (j == 0) {
                    i++;
                } else {
                    j = pi_table[j - 1];
                }
            }

        }

        if (j == p.length()) {
            System.out.println("Found at\t" + (i - j));
        } else {
            System.out.println("Not Found " );
        }
    }

}
