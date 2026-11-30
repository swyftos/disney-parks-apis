package am0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes31.dex */
public final class o2 extends s9 {
    public static final o2 a = new o2();
    public static final p1 b = new p1();
    public static final qn c;

    static {
        qn qnVarA = p4.a();
        c = qnVarA;
        qnVarA.b();
    }

    @Override // am0.s9
    public final p4 a(Runnable runnable) {
        runnable.run();
        return c;
    }

    @Override // am0.s9
    public final p4 b(Runnable runnable, long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException("This scheduler doesn't support delayed execution");
    }

    @Override // am0.s9
    public final s8 c() {
        return b;
    }
}
