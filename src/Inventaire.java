public class App {

  private static final String[] CODES = {"A001", "A002", "A003"};

  public static void main(String[] args) {
    System.out.println("Inventaire : 0 article");
  }

  public static boolean rechercherParCode(String code) {
    for (String c : CODES) {
      if (c.equals(code)) {
        return true;
      }
    }
    return false;
  }
  public static int compterArticles() {
    return CODES.length;
  }
}