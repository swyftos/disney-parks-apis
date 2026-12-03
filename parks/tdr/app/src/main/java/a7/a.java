package a7;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a7.a$a, reason: collision with other inner class name */
    public enum EnumC0046a {
        Encrypt,
        Decrypt
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format("%02X", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static String b(byte[] bArr, int i, int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append(String.format("%02X", Byte.valueOf(bArr[i + i3])));
        }
        return sb.toString();
    }

    public static int c(byte b) {
        return b & 255;
    }

    public static int d(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int e(byte[] bArr, int i, int i2) {
        int i3;
        byte b;
        if (i2 == 4) {
            i3 = ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
            b = bArr[i + 3];
        } else {
            if (i2 != 2) {
                return 0;
            }
            i3 = (bArr[i] & 255) << 8;
            b = bArr[i + 1];
        }
        return (b & 255) | i3;
    }

    public static byte[] f(EnumC0046a enumC0046a, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr3 == null || bArr3.length < 1) {
            return new byte[0];
        }
        if (bArr == null || bArr.length < 1) {
            return new byte[0];
        }
        if (bArr.length < 1) {
            return new byte[0];
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/pkcs7padding");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            if (enumC0046a == EnumC0046a.Encrypt) {
                cipher.init(1, secretKeySpec, ivParameterSpec);
            } else {
                cipher.init(2, secretKeySpec, ivParameterSpec);
            }
            return cipher.doFinal(bArr3);
        } catch (Exception e) {
            e.getLocalizedMessage();
            return new byte[0];
        }
    }

    public static String g(byte[] bArr) {
        int i = 0;
        while (i < bArr.length && bArr[i] != 0) {
            i++;
        }
        return new String(bArr, 0, i);
    }

    public static byte[] h(String str) {
        String strReplaceAll = str.replace("0x", "").replaceAll("[^0-9a-fA-F]", "");
        if (strReplaceAll.length() % 2 != 0) {
            strReplaceAll = "0" + strReplaceAll;
        }
        int length = strReplaceAll.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(strReplaceAll.substring(i2, i2 + 2), 16);
        }
        return bArr;
    }

    public static byte[] i(int i) {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException unused) {
            secureRandom = new SecureRandom();
        }
        byte[] bArr = new byte[i];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    public static void j(byte[] bArr, int i, long j, int i2) {
        if (i2 == 2) {
            bArr[i] = (byte) (j >> 8);
            bArr[i + 1] = (byte) j;
        } else if (i2 == 4) {
            bArr[i] = (byte) (j >> 24);
            bArr[i + 1] = (byte) (j >> 16);
            bArr[i + 2] = (byte) (j >> 8);
            bArr[i + 3] = (byte) j;
        }
    }
}
