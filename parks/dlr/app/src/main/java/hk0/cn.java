package hk0;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cn implements ck, p4 {
    public final ck a;
    public p4 b;
    public final /* synthetic */ eo c;

    public cn(eo eoVar, ck ckVar) {
        this.c = eoVar;
        this.a = ckVar;
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        try {
            this.c.b.accept(p4Var);
            if (d9.a(this.b, p4Var)) {
                this.b = p4Var;
                this.a.a(this);
            }
        } catch (Throwable th) {
            gd.a(th);
            p4Var.b();
            this.b = d9.DISPOSED;
            ck ckVar = this.a;
            ckVar.a(ek.INSTANCE);
            ckVar.onError(th);
        }
    }

    @Override // hk0.p4
    public final void b() {
        try {
            this.c.g.run();
        } catch (Throwable th) {
            gd.a(th);
            w.f(th);
        }
        this.b.b();
    }

    @Override // hk0.ck
    public final void onComplete() {
        if (this.b == d9.DISPOSED) {
            return;
        }
        try {
            this.c.d.run();
            this.c.e.run();
            this.a.onComplete();
            try {
                this.c.f.run();
            } catch (Throwable th) {
                gd.a(th);
                w.f(th);
            }
        } catch (Throwable th2) {
            gd.a(th2);
            this.a.onError(th2);
        }
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        if (this.b == d9.DISPOSED) {
            w.f(th);
            return;
        }
        try {
            this.c.c.accept(th);
            this.c.e.run();
        } catch (Throwable th2) {
            gd.a(th2);
            th = new e8(Arrays.asList(th, th2));
        }
        this.a.onError(th);
        try {
            this.c.f.run();
        } catch (Throwable th3) {
            gd.a(th3);
            w.f(th3);
        }
    }
}
