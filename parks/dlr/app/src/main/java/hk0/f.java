package hk0;

import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f extends ThreadPoolExecutor implements AutoCloseable {
    public volatile int a;
    public final AtomicInteger b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(hd threadFactory) {
        super(0, IntCompanionObject.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), threadFactory);
        Intrinsics.checkNotNullParameter("network", "name");
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        this.b = new AtomicInteger(0);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        this.b.decrementAndGet();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        this.a = Math.max(this.a, this.b.getAndIncrement());
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.activity.m0.a(this);
    }
}
