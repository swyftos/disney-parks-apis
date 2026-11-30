package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class bc {
    public final cb a;
    public final i8 b;

    public bc(cb cbVar, i8 i8Var) {
        Intrinsics.checkNotNullParameter(cbVar, "scrollRecorder");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        this.a = cbVar;
        this.b = i8Var;
    }
}
