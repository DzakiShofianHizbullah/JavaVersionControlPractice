import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String username = "admin";
        String password = "12345";

        System.out.print("Masukkan username: ");
        String userInput = input.nextLine();

        System.out.print("Masukkan password: ");
        String passInput = input.nextLine();

        if (userInput.equals(username) && passInput.equals(password)) {
            System.out.println("Login berhasil! Selamat datang, " + username + ".");
        } else {
            System.out.println("Login gagal! Username atau password salah.");
        }

        input.close();
    }
}
