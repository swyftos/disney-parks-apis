package mp0;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class e {
    private static final dq0.c a = dq0.e.l(e.class);

    public static boolean a(String str, int i) {
        int iA = vp0.a.a(i);
        try {
            int maxAllowedKeyLength = Cipher.getMaxAllowedKeyLength(str);
            boolean z = iA <= maxAllowedKeyLength;
            if (z) {
                return z;
            }
            a.a("max allowed key length for {} is {}", str, Integer.valueOf(maxAllowedKeyLength));
            return z;
        } catch (NoSuchAlgorithmException e) {
            a.a("Unknown/unsupported algorithm, {} {}", str, e);
            return false;
        }
    }
}
