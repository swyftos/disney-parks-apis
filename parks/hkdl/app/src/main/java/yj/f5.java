package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f5 {
    public final uj.b a;
    public final rc b;
    public final xi.b c;
    public final aj.c d;

    public f5(uj.b bVar, rc rcVar, xi.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "csApplicationModule");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(bVar2, "configuration");
        this.a = bVar;
        this.b = rcVar;
        this.c = bVar2;
        this.d = new aj.c(null, 1, null);
    }
}
