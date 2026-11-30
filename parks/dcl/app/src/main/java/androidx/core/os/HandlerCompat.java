package androidx.core.os;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class HandlerCompat {
    public static Handler createAsync(Looper looper) {
        return Api28Impl.createAsync(looper);
    }

    private HandlerCompat() {
    }

    private static class Api28Impl {
        private Api28Impl() {
        }

        public static Handler createAsync(Looper looper) {
            return Handler.createAsync(looper);
        }
    }
}
