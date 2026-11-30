package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class i1 implements p7.a {
    public final q7 a;
    public final rc b;
    public final dj.e c;
    public final aj.c d;

    public i1(q7 q7Var, rc rcVar, dj.e eVar) {
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = q7Var;
        this.b = rcVar;
        this.c = eVar;
        this.d = new aj.c("ScreenOrientationChangeHandler");
    }

    @Override // yj.p7.a
    public final void a(int i, int i2) {
        int iT = this.c.t(i);
        int iT2 = this.c.t(i2);
        this.d.f("Screen dimensions: " + i + 'x' + i2 + ", " + iT + 'x' + iT2 + "dp");
        ji.a aVar = (ji.a) q7.b(this.a, 5);
        aVar.k = iT;
        aVar.l = iT2;
        this.b.b(aVar);
        aj.c cVar = this.d;
        StringBuilder sb = new StringBuilder("message sent to the reservoir: [ ");
        sb.append(aVar);
        sb.append(" ]");
        cVar.f(sb.toString());
    }
}
