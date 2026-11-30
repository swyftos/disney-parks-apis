package ak;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class z3 implements v3 {

    @NotNull
    public final o3 a;

    public z3(@NotNull o3 o3Var) {
        Intrinsics.checkNotNullParameter(o3Var, "etrSessionEventTracker");
        this.a = o3Var;
    }

    @Override // ak.v3
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("etrs", String.valueOf(this.a.a));
    }
}
