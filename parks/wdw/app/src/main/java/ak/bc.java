package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class bc {

    @NotNull
    public final cb a;

    @NotNull
    public final i8 b;

    public bc(@NotNull cb cbVar, @NotNull i8 i8Var) {
        Intrinsics.checkNotNullParameter(cbVar, "scrollRecorder");
        Intrinsics.checkNotNullParameter(i8Var, "snapshotPausingController");
        this.a = cbVar;
        this.b = i8Var;
    }
}
