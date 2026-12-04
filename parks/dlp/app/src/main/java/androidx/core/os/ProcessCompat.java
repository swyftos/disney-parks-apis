package androidx.core.os;

import android.os.Process;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
public final class ProcessCompat {
    public static boolean isApplicationUid(int i) {
        return Api24Impl.isApplicationUid(i);
    }

    static class Api24Impl {
        static boolean isApplicationUid(int i) {
            return Process.isApplicationUid(i);
        }
    }
}
