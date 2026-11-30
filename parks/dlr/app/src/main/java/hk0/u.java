package hk0;

import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class u extends fd {
    public final ck h;
    public final k3 i;
    public final op j;
    public volatile boolean k;

    public u(ck ckVar, k3 k3Var, ea eaVar, int i) {
        super(i, eaVar);
        this.h = ckVar;
        this.i = k3Var;
        this.j = new op(this);
    }

    @Override // hk0.fd
    public final void c() {
        cp cpVar;
        boolean z;
        if (getAndIncrement() != 0) {
            return;
        }
        xm xmVar = this.a;
        ea eaVar = this.c;
        a1 a1Var = this.d;
        while (!this.g) {
            if (xmVar.get() == null || (eaVar != ea.IMMEDIATE && (eaVar != ea.BOUNDARY || this.k))) {
                if (!this.k) {
                    boolean z2 = this.f;
                    try {
                        Object objD = a1Var.d();
                        if (objD != null) {
                            Object objApply = this.i.apply(objD);
                            Objects.requireNonNull(objApply, "The mapper returned a null CompletableSource");
                            cpVar = (cp) objApply;
                            z = false;
                        } else {
                            cpVar = null;
                            z = true;
                        }
                        if (z2 && z) {
                            this.g = true;
                        } else if (!z) {
                            this.k = true;
                            ((g) cpVar).l(this.j);
                        }
                    } catch (Throwable th) {
                        gd.a(th);
                        this.g = true;
                        a1Var.clear();
                        this.e.b();
                        xmVar.d(th);
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                this.g = true;
                a1Var.clear();
            }
            xmVar.b(this.h);
            return;
        }
        a1Var.clear();
    }
}
