package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class h9 {

    @NotNull
    public final r5 a;

    @NotNull
    public final i8 b;

    @NotNull
    public final dj.d c;

    public h9(@NotNull r5 r5Var, @NotNull i8 i8Var, @NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(r5Var, "scrollRecorder");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = r5Var;
        this.b = i8Var;
        this.c = dVar;
    }
}
