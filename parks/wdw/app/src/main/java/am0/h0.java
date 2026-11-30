package am0;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes31.dex */
public final class h0 extends g {
    public final cp a;
    public final s9 b;

    public h0(cp cpVar, s9 s9Var) {
        this.a = cpVar;
        this.b = s9Var;
    }

    @Override // am0.g
    public final void n(ck ckVar) {
        h hVar = new h(ckVar, this.a);
        ckVar.a(hVar);
        p4 p4VarA = this.b.a(hVar);
        tl tlVar = hVar.b;
        tlVar.getClass();
        d9.a((AtomicReference) tlVar, p4VarA);
    }
}
