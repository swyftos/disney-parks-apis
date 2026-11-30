package p4;

import android.os.Trace;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Deprecated
public final class n {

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
