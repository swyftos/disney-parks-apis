package W1;

import android.os.Trace;

/* JADX INFO: compiled from: TraceApi29Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class c {
    public static boolean a() {
        return Trace.isEnabled();
    }

    public static void b(String str, int i5) {
        Trace.setCounter(str, i5);
    }
}
