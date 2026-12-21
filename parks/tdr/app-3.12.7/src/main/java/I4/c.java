package I4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class c extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f2779a;

    public c(Looper looper) {
        super(looper);
        this.f2779a = Looper.getMainLooper();
    }

    public c(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f2779a = Looper.getMainLooper();
    }
}
