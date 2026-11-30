package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class hk {

    @NotNull
    public final e5 a;

    @NotNull
    public final long[] b;
    public int c;
    public long d;
    public boolean e;

    public hk(@NotNull e5 e5Var) {
        Intrinsics.checkNotNullParameter(e5Var, "systemClock");
        this.a = e5Var;
        this.b = new long[10];
    }
}
