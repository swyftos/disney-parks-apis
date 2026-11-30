package hk0;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class fd extends AtomicInteger implements rm, p4 {
    public final xm a = new xm();
    public final int b;
    public final ea c;
    public a1 d;
    public p4 e;
    public volatile boolean f;
    public volatile boolean g;

    public fd(int i, ea eaVar) {
        this.c = eaVar;
        this.b = i;
    }

    @Override // hk0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.e, p4Var)) {
            this.e = p4Var;
            if (p4Var instanceof r9) {
                r9 r9Var = (r9) p4Var;
                int iC = r9Var.c();
                if (iC == 1) {
                    this.d = r9Var;
                    this.f = true;
                    u uVar = (u) this;
                    uVar.h.a(uVar);
                    c();
                    return;
                }
                if (iC == 2) {
                    this.d = r9Var;
                    u uVar2 = (u) this;
                    uVar2.h.a(uVar2);
                    return;
                }
            }
            this.d = new vi(this.b);
            u uVar3 = (u) this;
            uVar3.h.a(uVar3);
        }
    }

    @Override // hk0.p4
    public final void b() {
        this.g = true;
        this.e.b();
        op opVar = ((u) this).j;
        opVar.getClass();
        d9.a(opVar);
        xm xmVar = this.a;
        xmVar.getClass();
        cb cbVar = cc.a;
        Throwable th = (Throwable) xmVar.get();
        cb cbVar2 = cc.a;
        if (th != cbVar2) {
            th = (Throwable) xmVar.getAndSet(cbVar2);
        }
        if (th != null && th != cbVar2) {
            w.f(th);
        }
        if (getAndIncrement() == 0) {
            this.d.clear();
        }
    }

    public abstract void c();

    @Override // hk0.rm
    public final void onComplete() {
        this.f = true;
        c();
    }

    @Override // hk0.rm
    public final void onError(Throwable th) {
        if (this.a.d(th)) {
            if (this.c == ea.IMMEDIATE) {
                op opVar = ((u) this).j;
                opVar.getClass();
                d9.a(opVar);
            }
            this.f = true;
            c();
        }
    }

    @Override // hk0.rm
    public final void onNext(Object obj) {
        if (obj != null) {
            this.d.a(obj);
        }
        c();
    }
}
