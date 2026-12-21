package YU;

import com.cyberfend.cyfsecurity.CircleProgressBar;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes.dex */
public class M {
    static String FiDuYd;
    static String iVNLQF;
    static String vsrIKd;

    static {
        uh(false);
    }

    M() {
    }

    static String encode(String str) {
        try {
            byte[] bytes = str.getBytes(vsrIKd);
            StringBuffer stringBuffer = new StringBuffer(bytes.length);
            for (byte b : bytes) {
                if (b < 33 || b > 126 || b == 34 || b == 37 || b == 39 || b == 44 || b == 92) {
                    stringBuffer.append('%');
                    char cForDigit = Character.forDigit((b >> 4) & 15, 16);
                    if (Character.isLetter(cForDigit)) {
                        cForDigit = (char) (cForDigit - ' ');
                    }
                    stringBuffer.append(cForDigit);
                    char cForDigit2 = Character.forDigit(b & 15, 16);
                    if (Character.isLetter(cForDigit2)) {
                        cForDigit2 = (char) (cForDigit2 - ' ');
                    }
                    stringBuffer.append(cForDigit2);
                } else {
                    stringBuffer.append((char) b);
                }
            }
            return stringBuffer.toString();
        } catch (UnsupportedEncodingException unused) {
            return iVNLQF;
        } catch (Exception unused2) {
            return "";
        }
    }

    public static String hashStringSHA256(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(FiDuYd).digest(str.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    static int intToChecksum(int i) {
        return stringToInt(String.valueOf(i));
    }

    public static int stringToInt(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            try {
                char cCharAt = str.charAt(i2);
                if (cCharAt < 128) {
                    i += cCharAt;
                }
            } catch (Exception unused) {
                return -2;
            }
        }
        return i;
    }

    public static long toNumber(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static /* synthetic */ void uh(boolean z) {
        if (z) {
            uh(false);
        }
        FiDuYd = CircleProgressBar.zw("JM^\"\u001f\u001c\u001a");
        iVNLQF = CircleProgressBar.zw("lqy7\u0000LBHMEE2cVP");
        vsrIKd = CircleProgressBar.zw("LQY\"\u0015");
    }
}
