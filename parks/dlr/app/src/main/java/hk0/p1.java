package hk0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p1 extends s8 {
    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // hk0.p4
    public final void b() {
    }

    @Override // hk0.s8
    public final p4 b(Runnable runnable) {
        runnable.run();
        return o2.c;
    }
}
