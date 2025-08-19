import java.util.ArrayList;
import java.util.List;

public class PasswordManager {
  private List<Password> passwords;

  public PasswordManager() {
    this.passwords = new ArrayList<>();
  }

  public void addPassword(String name, int length) {
    Password p = new Password(name, length);
    passwords.add(p);
  }

  public void showPasswords() {
    if (passwords.isEmpty()) {
      System.out.println("No hay contraseñas guardadas.");
    } else {
      for (Password p : passwords) {
        System.out.println(p);
      }
    }
  }
}
