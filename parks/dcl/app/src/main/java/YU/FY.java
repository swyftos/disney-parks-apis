package YU;

import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class FY {
    public static String decodeBase64(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static String encodeBase64(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }
}
