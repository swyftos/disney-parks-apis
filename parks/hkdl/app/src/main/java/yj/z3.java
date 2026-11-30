package yj;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z3 implements v3 {
    public final o3 a;

    public z3(o3 o3Var) {
        Intrinsics.checkNotNullParameter(o3Var, "etrSessionEventTracker");
        this.a = o3Var;
    }

    @Override // yj.v3
    public final Pair<String, String> a() {
        return TuplesKt.to("etrs", String.valueOf(this.a.a));
    }
}
