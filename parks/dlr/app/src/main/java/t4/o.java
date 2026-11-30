package t4;

import android.os.Trace;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Deprecated
public final class o {

    static class a {
        static boolean a() {
            return Trace.isEnabled();
        }
    }

    public static void a(String str) {
        Trace.beginSection(str);
    }

    public static void b() {
        Trace.endSection();
    }

    public static boolean c() {
        return a.a();
    }
}
