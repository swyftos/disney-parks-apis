package go0;

import android.os.Trace;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class c implements AutoCloseable {
    private c(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 124) + "...";
        }
        Trace.beginSection(str);
    }

    public static c a(String str) {
        return new c(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.endSection();
    }
}
