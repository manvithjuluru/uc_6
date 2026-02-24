public class uc_6 {

    public static void main(String[] args) {
        printBanner();
    }
    static void printBanner() {

        String[] bannerLines = {
            borderLine(),
            oopsLine(),
            oopsLine(),
            borderLine()
        };

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
    static String borderLine() {
        return String.join("", "*", "*", "*", "*", "*", "*", "*", "*");
    }

    static String oopsLine() {
        return String.join("", "*", " ", letterO(), letterO(), letterP(), letterS(), " ", "*");
    }

    static String letterO() {
        return "O";
    }

    static String letterP() {
        return "P";
    }

    static String letterS() {
        return "S";
    }
}