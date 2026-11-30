package yj;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class o9 implements v3 {
    public final z9 a;

    public o9(z9 z9Var) {
        Intrinsics.checkNotNullParameter(z9Var, "lastEventTimeTracker");
        this.a = z9Var;
    }

    @Override // yj.v3
    public final Pair<String, String> a() {
        return TuplesKt.to("let", String.valueOf(this.a.a));
    }
}
