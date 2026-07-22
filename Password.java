import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Scanner;

public class Password {
    public static String hashPassword(String password){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            //abstract class and it has static methods
            //it returns an object that knows how to perform sha-256 algorithm

            byte[] hash = md.digest(password.getBytes());
            //SHA-256 produces 256 bit(32 byte) binary hash
            //it returns array of byte with binary data hence we cannot display it 

            StringBuilder sb = new StringBuilder();
            //StringBuilder is used because it avoids creating a new String object on every concatenation.
            for(byte b : hash){
                sb.append(String.format("%02x", Byte.toUnsignedInt(b)));
                // % → format this value
                // 0 → pad with zeros
                // 2 → make it 2 characters wide
                // x → convert to lowercase hexadecimal
                // b → the byte we're formatting
                // for byte 8 output -> 08
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm not found", e);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Password: ");
        String password = sc.nextLine();
        String hashedPassword = Password.hashPassword(password);
        System.out.println("Original Password: "+password);
        System.out.println("Hashed Password: "+hashedPassword);
        sc.close();
    }
}
