package ak;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class o9 implements v3 {

    @NotNull
    public final z9 a;

    public o9(@NotNull z9 z9Var) {
        Intrinsics.checkNotNullParameter(z9Var, "lastEventTimeTracker");
        this.a = z9Var;
    }

    @Override // ak.v3
    @NotNull
    public final Pair<String, String> a() {
        return TuplesKt.to("let", String.valueOf(this.a.a));
    }
}
