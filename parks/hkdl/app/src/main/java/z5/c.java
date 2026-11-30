package z5;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Executor f24742a;

    public static synchronized Executor a() {
        try {
            if (f24742a == null) {
                f24742a = t0.V0("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f24742a;
    }
}
