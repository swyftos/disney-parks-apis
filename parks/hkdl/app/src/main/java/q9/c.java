package q9;

import android.os.Trace;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c {
    public static void a(String str, int i) {
        Trace.beginAsyncSection(str, i);
    }

    public static void b(String str, int i) {
        Trace.endAsyncSection(str, i);
    }

    public static boolean c() {
        return Trace.isEnabled();
    }
}
