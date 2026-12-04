package androidx.core.database;

import android.database.CursorWindow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes.dex */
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
