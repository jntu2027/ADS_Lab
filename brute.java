import java.util.Scanner;

public class brute {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String:\t");
        String s = sc.nextLine();

        System.out.print("Enter the Pattern:\t");
        String p = sc.nextLine();

        for(int index = 0; index < s.length() ; index++){
            int i = index;
            int j = 0;

            while (j < p.length() && i < s.length()) {
                if (s.charAt(i) == p.charAt(j)) {
                    i++;
                    j++;
                } else {
                    break;
                }
            }

            if (j == p.length()) {
                System.out.println("Found at " + index);
                System.exit(0);
            }
        }
        System.out.println("Not found");
    }
}
