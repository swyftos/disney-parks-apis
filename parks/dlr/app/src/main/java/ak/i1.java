package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class i1 implements p7.a {

    @NotNull
    public final q7 a;

    @NotNull
    public final rc b;

    @NotNull
    public final fj.e c;

    @NotNull
    public final cj.c d;

    public i1(@NotNull q7 q7Var, @NotNull rc rcVar, @NotNull fj.e eVar) {
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(eVar, "deviceInfo");
        this.a = q7Var;
        this.b = rcVar;
        this.c = eVar;
        this.d = new cj.c("ScreenOrientationChangeHandler");
    }

    @Override // ak.p7.a
    public final void n(int i, int i2) {
        int iT = this.c.t(i);
        int iT2 = this.c.t(i2);
        this.d.f("Screen dimensions: " + i + 'x' + i2 + ", " + iT + 'x' + iT2 + "dp");
        ji.a aVar = (ji.a) q7.b(this.a, 5);
        aVar.k = iT;
        aVar.l = iT2;
        this.b.a(aVar);
        cj.c cVar = this.d;
        StringBuilder sb = new StringBuilder("message sent to the reservoir: [ ");
        sb.append(aVar);
        sb.append(" ]");
        cVar.f(sb.toString());
    }
}
