package ke;

import android.annotation.SuppressLint;
import android.app.Application;
import com.cyberfend.cyfsecurity.c;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@SuppressLint({"Registered"})
public class a {
    public static char[] a;

    /* JADX INFO: renamed from: ke.a$a, reason: collision with other inner class name */
    public interface InterfaceC0067a {
    }

    public static synchronized String a() {
        String strU;
        try {
            strU = c.u();
            if (strU == null) {
                strU = c("pR]bmh`\u0018otXSl~");
            }
        } catch (Throwable unused) {
            return c("pR]bmh`\u0018otXSl~");
        }
        return strU;
    }

    public static synchronized void b(Application application, String str) {
        c.w(application, str);
    }

    /* JADX WARN: Incorrect return type in method signature: ()V */
    public static /* synthetic */ String c(String str) {
        if (a == null) {
            a = new char[32767];
            int i = 3;
            for (int i2 = 0; i2 < 32767; i2++) {
                i = ((i + (i ^ i2)) + 77) % 63;
                a[i2] = (char) i;
            }
        }
        char[] cArr = new char[str.length()];
        char[] charArray = str.toCharArray();
        for (int i3 = 0; i3 < str.length(); i3++) {
            cArr[i3] = (char) (cArr[i3] + ((char) (charArray[i3] ^ a[i3])));
        }
        return new String(cArr);
    }
}
