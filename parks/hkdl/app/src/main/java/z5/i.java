package z5;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public interface i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f24790a = new l0();

    long a();

    void b();

    r c(Looper looper, Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();
}
