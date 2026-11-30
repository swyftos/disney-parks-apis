package am0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes31.dex */
public final class p1 extends s8 {
    @Override // am0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // am0.p4
    public final void b() {
    }

    @Override // am0.s8
    public final p4 b(Runnable runnable) {
        runnable.run();
        return o2.c;
    }
}
