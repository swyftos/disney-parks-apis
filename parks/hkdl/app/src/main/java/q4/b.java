package q4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class b {
    static Handler a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
