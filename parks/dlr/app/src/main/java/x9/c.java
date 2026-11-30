package x9;

import android.os.Trace;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

    public static void d(String str, int i) {
        Trace.setCounter(str, i);
    }
}
