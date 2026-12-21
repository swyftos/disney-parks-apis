package androidx.core.database;

import android.database.CursorWindow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes.dex */
public final class CursorWindowCompat {
    public static CursorWindow create(String str, long j) {
        return Api28Impl.createCursorWindow(str, j);
    }

    static class Api28Impl {
        static CursorWindow createCursorWindow(String str, long j) {
            return new CursorWindow(str, j);
        }
    }
}
