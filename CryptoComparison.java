import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class CryptoComparison {

    public static void main(String[] args) throws Exception {

        String plaintext = "Universitas Muhammadiyah Makassar";

        System.out.println("PLAINTEXT : " + plaintext);

        KeyGenerator keyGen = KeyGenerator.getInstance("AES");
        keyGen.init(128);
        SecretKey aesKey = keyGen.generateKey();

        Cipher aesCipher = Cipher.getInstance("AES");

        long startAES = System.nanoTime();

        aesCipher.init(Cipher.ENCRYPT_MODE, aesKey);
        byte[] aesEncrypted =
                aesCipher.doFinal(
                        plaintext.getBytes()
                );

        long endAES = System.nanoTime();

        String aesCipherText =
                Base64.getEncoder()
                        .encodeToString(
                                aesEncrypted
                        );

        KeyPairGenerator keyPairGenerator =
                KeyPairGenerator.getInstance("RSA");

        keyPairGenerator.initialize(2048);

        KeyPair keyPair =
                keyPairGenerator.generateKeyPair();

        Cipher rsaCipher =
                Cipher.getInstance("RSA");

        long startRSA = System.nanoTime();

        rsaCipher.init(
                Cipher.ENCRYPT_MODE,
                keyPair.getPublic()
        );

        byte[] rsaEncrypted =
                rsaCipher.doFinal(
                        plaintext.getBytes()
                );

        long endRSA = System.nanoTime();

        String rsaCipherText =
                Base64.getEncoder()
                        .encodeToString(

                                rsaEncrypted
                        );

        System.out.println("\n===== AES =====");

        System.out.println(
                "Ciphertext : "
                        + aesCipherText
        );
        System.out.println(
                "Ukuran Ciphertext : "
                        + aesCipherText.length()
                        + " karakter"
        );
        System.out.println(
                "Waktu Enkripsi : "
                        + (endAES - startAES)
                        + " ns"
        );
        System.out.println("\n===== RSA =====");
        System.out.println(
                "Ciphertext : "
                        + rsaCipherText
        );
        System.out.println(
                "Ukuran Ciphertext : "
                        + rsaCipherText.length()
                        + " karakter"
        );
        System.out.println(
                "Waktu Enkripsi : "
                        + (endRSA - startRSA)
                        + " ns"
        );
    }
}