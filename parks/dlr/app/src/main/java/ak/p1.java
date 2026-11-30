package ak;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class p1 implements v3 {

    @NotNull
    public final e1 a;

    public p1(@NotNull e1 e1Var) {
        Intrinsics.checkNotNullParameter(e1Var, "etrScreenEventTracker");
        this.a = e1Var;
    }

    @Override // ak.v3
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("etrp", String.valueOf(this.a.a));
    }
}
