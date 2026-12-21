package V1;

import android.os.Trace;

/* JADX INFO: compiled from: TraceApi29Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class c {
    public static boolean a() {
        return Trace.isEnabled();
    }

    public static void b(String str, int i10) {
        Trace.setCounter(str, i10);
    }
}
