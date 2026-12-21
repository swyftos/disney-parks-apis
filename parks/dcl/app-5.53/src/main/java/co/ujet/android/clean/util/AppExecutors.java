package co.ujet.android.clean.util;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class AppExecutors {
    public static AppExecutors c;
    public final ExecutorService a;
    public final Executor b;

    public static class MainThreadExecutor implements Executor {
        public final Handler a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.a.post(runnable);
        }
    }

    public AppExecutors() {
        new DiskIOThreadExecutor();
        this.a = Executors.newFixedThreadPool(3);
        this.b = new MainThreadExecutor();
    }

    public final ExecutorService a() {
        return this.a;
    }
}
