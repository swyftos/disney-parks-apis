package hk0;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c9 extends s8 {
    public final he a;
    public final j2 b;
    public final he c;
    public final ab d;
    public volatile boolean e;

    public c9(ab abVar) {
        this.d = abVar;
        he heVar = new he();
        this.a = heVar;
        j2 j2Var = new j2();
        this.b = j2Var;
        he heVar2 = new he();
        this.c = heVar2;
        heVar2.a(heVar);
        heVar2.a(j2Var);
    }

    @Override // hk0.s8
    public final p4 a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.e ? ek.INSTANCE : this.d.c(runnable, j, timeUnit, this.b);
    }

    @Override // hk0.p4
    public final void b() {
        if (this.e) {
            return;
        }
        this.e = true;
        this.c.b();
    }

    @Override // hk0.s8
    public final p4 b(Runnable runnable) {
        return this.e ? ek.INSTANCE : this.d.c(runnable, 0L, TimeUnit.MILLISECONDS, this.a);
    }
}
