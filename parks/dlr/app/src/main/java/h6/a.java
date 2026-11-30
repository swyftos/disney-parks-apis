package h6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private static Executor a;

    public static synchronized Executor a() {
        try {
            if (a == null) {
                a = q0.V0("ExoPlayer:BackgroundExecutor");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return a;
    }
}
