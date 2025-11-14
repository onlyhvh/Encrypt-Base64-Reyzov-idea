import net.jpountz.lz4.LZ4Compressor;
import net.jpountz.lz4.LZ4Factory;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Base64;

public class Main {

    public static void main(String[] args) throws NoSuchPaddingException, NoSuchAlgorithmException, IllegalBlockSizeException, BadPaddingException, InvalidKeyException {
        System.out.println(reyzovwakeenvelooyp("Amazonka"));
    }

    /**
     * СОЗДАНО В ОБРАЗОВАТЕЛЬНЫХ ЦЕЛЯХ
     *
     * @param maincpp
     * @return
     * @throws NoSuchPaddingException
     * @throws NoSuchAlgorithmException
     * @throws InvalidKeyException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public static byte[] reyzovwakeenvelooyp(String maincpp) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Cipher cipher = Cipher.getInstance("AES");

        cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec("A2d!kLz@pQw#7sX9".getBytes(StandardCharsets.UTF_8), "AES")); // ТУТ ВАШ КЛЮЧ НА 16 СИМВОЛОВ (A2d!kLz@pQw#7sX9)

        byte[] f = cipher.doFinal(maincpp.getBytes(StandardCharsets.UTF_8));

        // 35 итераций, в каждой из них мы принимаем прошлое значение base64, и опять его переводим в base64 (структура ниже)
        // base64 -> base64 -> base64 -> base64 -> base64 и так 35 раз + каждый в каждой иттерации мы делаем шифр цезаря на -3 символа (структура ниже)
        // base64 + cessar (-3) - > base64 + cessar (-3) -> base64 + cessar (-3) и так 35 раз

        String string = Base64.getEncoder().encodeToString(f);

        generationbyreyzowpforlocationpurpuronly:
        for (int i = 1; i < 35; i++) {
            byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
            string = Base64.getEncoder().encodeToString(bytes);
            StringBuilder stringBuilder = new StringBuilder();
            for (char c : string.toCharArray()) {
                stringBuilder.append((char) (c - 3));
            }
            string = stringBuilder.toString();
        }

        // Копрессия через либку (не китайская)...
        return compress(string.getBytes(StandardCharsets.UTF_8));

    }

    public static byte[] compress(byte[] data) {
        LZ4Factory factory = LZ4Factory.fastestInstance();
        LZ4Compressor compressor = factory.fastCompressor();
        int max = compressor.maxCompressedLength(data.length);
        byte[] compressed = new byte[max];
        int compressedLength = compressor.compress(data, 0, data.length, compressed, 0, max);
        return Arrays.copyOf(compressed, compressedLength);
    }
}