import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    PasswordManager manager = new PasswordManager();

    while (true) {
      System.out.println("--- Generador de Contraseñas ---");
      System.out.println("1. Generar nueva contraseña");
      System.out.println("2. Mostrar contraseñas guardadas");
      System.out.println("3. Salir");
      System.out.print("Elige una opción: ");
      int opcion = sc.nextInt();
      sc.nextLine();

      switch (opcion) {
        case 1:
          System.out.print("Nombre para la contraseña: ");
          String name = sc.nextLine();

          System.out.print("Longitud de la contraseña: ");
          int length = sc.nextInt();

          manager.addPassword(name, length);
          System.out.println("Contraseña generada y guardada.");
          break;
        case 2:
          manager.showPasswords();
          break;
        case 3:
          System.out.println("Saliendo...");
          sc.close();
          return;
        default:
          System.out.println("Opción no válida.");
      }
    }
  }

}
