package P4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class a extends Handler {
    private final Looper a;

    public a(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }
}
