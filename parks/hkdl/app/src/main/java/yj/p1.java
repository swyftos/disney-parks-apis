package yj;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class p1 implements v3 {
    public final e1 a;

    public p1(e1 e1Var) {
        Intrinsics.checkNotNullParameter(e1Var, "etrScreenEventTracker");
        this.a = e1Var;
    }

    @Override // yj.v3
    public final Pair<String, String> a() {
        return TuplesKt.to("etrp", String.valueOf(this.a.a));
    }
}
