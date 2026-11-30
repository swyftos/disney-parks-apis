package pp0;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class e {
    private static final Logger a = LoggerFactory.getLogger((Class<?>) e.class);

    public static boolean a(String str, int i) {
        int iA = yp0.a.a(i);
        try {
            int maxAllowedKeyLength = Cipher.getMaxAllowedKeyLength(str);
            boolean z = iA <= maxAllowedKeyLength;
            if (z) {
                return z;
            }
            a.debug("max allowed key length for {} is {}", str, Integer.valueOf(maxAllowedKeyLength));
            return z;
        } catch (NoSuchAlgorithmException e) {
            a.debug("Unknown/unsupported algorithm, {} {}", str, e);
            return false;
        }
    }
}
