package com.launchdarkly.sdk.android;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class d implements x1 {
    private final Application a;
    private final le0.c c;
    private final ScheduledExecutorService d = Executors.newSingleThreadScheduledExecutor();
    private final Handler b = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        final /* synthetic */ Runnable a;

        a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.b(this.a);
        }
    }

    d(Application application, le0.c cVar) {
        this.a = application;
        this.c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Runnable runnable) {
        if (runnable != null) {
            try {
                runnable.run();
            } catch (RuntimeException e) {
                i1.c(this.c, e, "Unexpected exception from asynchronous task", new Object[0]);
            }
        }
    }

    private Runnable c(Runnable runnable) {
        return new a(runnable);
    }

    @Override // com.launchdarkly.sdk.android.x1
    public void K1(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            b(runnable);
        } else {
            this.b.post(c(runnable));
        }
    }

    @Override // com.launchdarkly.sdk.android.x1
    public ScheduledFuture<?> S1(Runnable runnable, long j) {
        return this.d.schedule(c(runnable), j, TimeUnit.MILLISECONDS);
    }

    @Override // com.launchdarkly.sdk.android.x1
    public ScheduledFuture<?> Z0(Runnable runnable, long j, long j2) {
        return this.d.scheduleAtFixedRate(c(runnable), j, j2, TimeUnit.MILLISECONDS);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.d.shutdownNow();
    }
}
