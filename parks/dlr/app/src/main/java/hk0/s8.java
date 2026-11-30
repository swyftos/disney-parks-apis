package hk0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class s8 implements p4 {
    public abstract p4 a(Runnable runnable, long j, TimeUnit timeUnit);

    public p4 b(Runnable runnable) {
        return a(runnable, 0L, TimeUnit.NANOSECONDS);
    }
}
