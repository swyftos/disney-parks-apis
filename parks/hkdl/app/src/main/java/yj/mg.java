package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class mg implements ek {
    public final jb a;
    public final bj.d b;
    public final s7.e c;
    public hj d;
    public fi e;

    public mg(jb jbVar, bj.d dVar, s7.e eVar) {
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        Intrinsics.checkNotNullParameter(eVar, "onExplanationDismissed");
        this.a = jbVar;
        this.b = dVar;
        this.c = eVar;
    }

    @Override // yj.ek
    public final void a(fi fiVar) {
        Intrinsics.checkNotNullParameter(fiVar, "callback");
        this.e = fiVar;
    }

    @Override // yj.ek
    public final void a() {
        this.c.invoke();
        this.d = null;
        this.e = null;
    }
}
