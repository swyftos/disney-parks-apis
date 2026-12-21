package p300x;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class F {
    public static F a(Executor executor, Handler handler) {
        return new C5653a(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
