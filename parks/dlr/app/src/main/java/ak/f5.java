package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class f5 {

    @NotNull
    public final wj.b a;

    @NotNull
    public final rc b;

    @NotNull
    public final zi.b c;

    @NotNull
    public final cj.c d;

    public f5(@NotNull wj.b bVar, @NotNull rc rcVar, @NotNull zi.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "csApplicationModule");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(bVar2, "configuration");
        this.a = bVar;
        this.b = rcVar;
        this.c = bVar2;
        this.d = new cj.c(null, 1, null);
    }
}
