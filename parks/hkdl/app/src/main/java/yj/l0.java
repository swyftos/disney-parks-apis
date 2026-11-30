package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l0 implements bj.d.b {
    public final bj.d a;
    public final aj.c b;
    public q c;
    public Object d;

    public l0(bj.d dVar) {
        aj.c cVar = new aj.c("SessionStateManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = dVar;
        this.b = cVar;
        this.c = new q(1L, 1L, 0);
        dVar.n(this);
        this.c = new q(dVar.d(bj.c.SESSION_ID, 1), dVar.d(bj.c.SCREEN_NUMBER, 0), 0);
        cVar.f("Updated state: sessionId = " + this.c.a + ", screenNumber = " + this.c.b);
    }

    public final synchronized q a() {
        q qVar;
        qVar = this.c;
        return new q(qVar.a, qVar.b, qVar.c);
    }

    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object, yj.b0] */
    @Override // bj.d.b
    public final void c(bj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        bj.c cVar2 = bj.c.SCREEN_NUMBER;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    long jD = this.a.d(cVar2, 0);
                    if (jD > 0) {
                        q qVar = this.c;
                        long j = qVar.b;
                        if (jD != j) {
                            q qVar2 = new q(qVar.a, j, 1);
                            ?? r12 = this.d;
                            if (r12 != 0) {
                                r12.b(qVar2);
                            }
                            this.c = new q(this.c.a, jD, 0);
                            this.b.f("Updated state: sessionId = " + this.c.a + ", screenNumber = " + this.c.b);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
