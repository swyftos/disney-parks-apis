package io.flutter.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class HandlerCompat {
    public static Handler createAsyncHandler(Looper looper) {
        return Handler.createAsync(looper);
    }
}
