package am0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class op extends AtomicReference implements ck {
    public final u a;

    public op(u uVar) {
        this.a = uVar;
    }

    @Override // am0.ck
    public final void a(p4 p4Var) {
        d9.a(this, p4Var);
    }

    @Override // am0.ck
    public final void onComplete() {
        u uVar = this.a;
        uVar.k = false;
        uVar.c();
    }

    @Override // am0.ck
    public final void onError(Throwable th) {
        u uVar = this.a;
        if (uVar.a.d(th)) {
            if (uVar.c != ea.END) {
                uVar.e.b();
            }
            uVar.k = false;
            uVar.c();
        }
    }
}
