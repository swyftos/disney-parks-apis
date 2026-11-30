package ak;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class q3 {

    @NotNull
    public final e5 a;
    public final long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    public q3(@NotNull e5 e5Var) {
        Intrinsics.checkNotNullParameter(e5Var, "systemClockInstantiable");
        this.a = e5Var;
        this.b = SystemClock.elapsedRealtime();
    }
}
