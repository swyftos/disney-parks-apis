package za;

import android.util.Base64;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class b {
    public static String a(String str) {
        return new String(Base64.decode(str, 0));
    }

    public static String b(String str) {
        return Base64.encodeToString(str.getBytes(), 0);
    }
}
