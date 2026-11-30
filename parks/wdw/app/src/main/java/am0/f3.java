package am0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes31.dex */
public final class f3 extends AtomicInteger implements ck, p4 {
    public final ck a;
    public final p5 b;
    public p4 c;

    public f3(ck ckVar, p5 p5Var) {
        this.a = ckVar;
        this.b = p5Var;
    }

    @Override // am0.ck
    public final void a(p4 p4Var) {
        if (d9.a(this.c, p4Var)) {
            this.c = p4Var;
            this.a.a(this);
        }
    }

    @Override // am0.p4
    public final void b() {
        this.c.b();
        c();
    }

    public final void c() {
        if (compareAndSet(0, 1)) {
            try {
                this.b.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        }
    }

    @Override // am0.ck
    public final void onComplete() {
        this.a.onComplete();
        c();
    }

    @Override // am0.ck
    public final void onError(Throwable th) {
        this.a.onError(th);
        c();
    }
}
