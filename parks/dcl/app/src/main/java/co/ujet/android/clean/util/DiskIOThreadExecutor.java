package co.ujet.android.clean.util;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class DiskIOThreadExecutor implements Executor {
    public final ExecutorService a = Executors.newSingleThreadExecutor();

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
