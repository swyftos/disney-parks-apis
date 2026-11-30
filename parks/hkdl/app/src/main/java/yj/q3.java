package yj;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class q3 {
    public final e5 a;
    public final long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;

    public q3(e5 e5Var) {
        Intrinsics.checkNotNullParameter(e5Var, "systemClockInstantiable");
        this.a = e5Var;
        this.b = SystemClock.elapsedRealtime();
    }
}
