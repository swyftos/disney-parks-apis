package hk0;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r7 extends AtomicBoolean implements p4 {
    public final rm a;
    public final r8 b;

    public r7(rm rmVar, r8 r8Var) {
        this.a = rmVar;
        this.b = r8Var;
    }

    @Override // hk0.p4
    public final void b() {
        if (compareAndSet(false, true)) {
            this.b.p(this);
        }
    }
}
