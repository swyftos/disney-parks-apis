package am0;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes31.dex */
public final class oe extends AtomicInteger implements p4, rm {
    public final ck a;
    public final k3 c;
    public final boolean d;
    public p4 f;
    public volatile boolean g;
    public final xm b = new xm();
    public final j2 e = new j2();

    public oe(ck ckVar, k3 k3Var, boolean z) {
        this.a = ckVar;
        this.c = k3Var;
        this.d = z;
        lazySet(1);
    }

    @Override // am0.rm
    public final void a(p4 p4Var) {
        if (d9.a(this.f, p4Var)) {
            this.f = p4Var;
            this.a.a(this);
        }
    }

    @Override // am0.p4
    public final void b() {
        this.g = true;
        this.f.b();
        this.e.b();
        xm xmVar = this.b;
        xmVar.getClass();
        cb cbVar = cc.a;
        Throwable th = (Throwable) xmVar.get();
        cb cbVar2 = cc.a;
        if (th != cbVar2) {
            th = (Throwable) xmVar.getAndSet(cbVar2);
        }
        if (th == null || th == cbVar2) {
            return;
        }
        w.f(th);
    }

    @Override // am0.rm
    public final void onComplete() {
        if (decrementAndGet() == 0) {
            this.b.a(this.a);
        }
    }

    @Override // am0.rm
    public final void onError(Throwable th) {
        if (this.b.d(th)) {
            if (!this.d) {
                this.g = true;
                this.f.b();
                this.e.b();
            } else if (decrementAndGet() != 0) {
                return;
            }
            this.b.a(this.a);
        }
    }

    @Override // am0.rm
    public final void onNext(Object obj) {
        try {
            Object objApply = this.c.apply(obj);
            Objects.requireNonNull(objApply, "The mapper returned a null CompletableSource");
            cp cpVar = (cp) objApply;
            getAndIncrement();
            sd sdVar = new sd(this);
            if (this.g || !this.e.a(sdVar)) {
                return;
            }
            ((g) cpVar).l(sdVar);
        } catch (Throwable th) {
            gd.a(th);
            this.f.b();
            onError(th);
        }
    }
}
