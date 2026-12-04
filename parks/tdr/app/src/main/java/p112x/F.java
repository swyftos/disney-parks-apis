package p112x;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraThreadConfig.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class F {
    public static F a(Executor executor, Handler handler) {
        return new C1440a(executor, handler);
    }

    public abstract Executor b();

    public abstract Handler c();
}
