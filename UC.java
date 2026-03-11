/**
 * Printing OOPS
 * @author Praanesh Krithik S
 * @version 5
 */

public class UC {
    public static void main(String[] args) {

        String[] lines = {
            String.join(" ", "*****", " ", "*****", " ", "*****", " ", "*****"),
            String.join(" ", "*   *", " ", "*   *", " ", "*   *", " ", "*    "),
            String.join(" ", "*   *", " ", "*   *", " ", "*   *", " ", "*    "),
            String.join(" ", "*   *", " ", "*   *", " ", "*****", " ", "*****"),
            String.join(" ", "*   *", " ", "*   *", " ", "*    ", " ", "    *"),
            String.join(" ", "*   *", " ", "*   *", " ", "*    ", " ", "    *"),
            String.join(" ", "*****", " ", "*****", " ", "*    ", " ", "*****")
        };

        for (String line : lines) {
            System.out.println(line);
        }
    }
}