package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class l5 {

    @NotNull
    public final dj.d a;

    @NotNull
    public final cj.c b;

    @NotNull
    public final j6 c;

    public l5(@NotNull dj.d dVar, @NotNull cj.c cVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferences");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = dVar;
        this.b = cVar;
        this.c = new j6();
    }
}
