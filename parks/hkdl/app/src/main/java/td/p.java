package td;

import com.adobe.marketing.mobile.internal.util.q;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public final class p {
    public static boolean a(String str) {
        if (m.a(str)) {
            return false;
        }
        try {
            new URL(str);
            return true;
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    public static String b(String str) {
        return q.a(str);
    }
}
