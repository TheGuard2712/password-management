import java.security.SecureRandom;

public class Password {
  private String name;
  private String password;

  private static final String MAYUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
  private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
  private static final String NUMEROS = "0123456789";
  private static final String ESPECIALES = "!@#$%^&*()-_=+[]{};:,.<>?/";
  private static final String TODOS = MAYUSCULAS + MINUSCULAS + NUMEROS + ESPECIALES;

  public Password(String name, int length) {
    this.name = name;
    this.password = generarPassword(length);
  }

  private String generarPassword(int length) {
    SecureRandom random = new SecureRandom();
    StringBuilder sb = new StringBuilder();

    sb.append(MAYUSCULAS.charAt(random.nextInt(MAYUSCULAS.length())));
    sb.append(MINUSCULAS.charAt(random.nextInt(MINUSCULAS.length())));
    sb.append(NUMEROS.charAt(random.nextInt(NUMEROS.length())));
    sb.append(ESPECIALES.charAt(random.nextInt(ESPECIALES.length())));

    for (int i = 4; i < length; i++) {
      sb.append(TODOS.charAt(random.nextInt(TODOS.length())));
    }

    return mezclar(sb.toString(), random);
  }

  private String mezclar(String input, SecureRandom random) {
    char[] array = input.toCharArray();
    for (int i = array.length - 1; i > 0; i--) {
      int j = random.nextInt(i + 1);
      char temp = array[i];
      array[i] = array[j];
      array[j] = temp;
    }
    return new String(array);
  }

  public String getName() {
    return name;
  }

  public String getPassword() {
    return password;
  }

  @Override
  public String toString() {
    return "Nombre: " + name + " | Contraseña: " + password;
  }
}
