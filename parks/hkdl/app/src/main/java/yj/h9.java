package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h9 {
    public final r5 a;
    public final i8 b;
    public final bj.d c;

    public h9(r5 r5Var, i8 i8Var, bj.d dVar) {
        Intrinsics.checkNotNullParameter(r5Var, "scrollRecorder");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = r5Var;
        this.b = i8Var;
        this.c = dVar;
    }
}
