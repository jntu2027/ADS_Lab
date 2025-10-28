import java.util.HashMap;
import java.util.Scanner;

public class Boyer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the String:\t");
        String s = sc.nextLine();

        System.out.print("Enter the Pattern:\t");
        String p = sc.nextLine();


        HashMap<Character, Integer> dict = new HashMap<>();
      
        for (int i = 0; i < p.length() - 1; i++) {
            dict.put(p.charAt(i), p.length() - 1 - i);
        }

        int index = p.length() - 1; 

        while (index < s.length()) {
            int j = p.length() - 1;
            int i = index;

            while (j >= 0 && s.charAt(i) == p.charAt(j)) {
                i--;
                j--;
            }

            if (j < 0) {
                System.out.println("Found at index: " + (i + 1));
                sc.close();
                return;
            } else {
                char mismatched = s.charAt(index);
                if (dict.containsKey(mismatched))
                    index += dict.get(mismatched);
                else
                    index += p.length();
            }
        }

        System.out.println("Not found");
        sc.close();
    }
}