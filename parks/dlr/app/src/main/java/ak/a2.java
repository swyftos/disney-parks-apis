package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a2 {

    @NotNull
    public final a9 a;

    @NotNull
    public final cj.c b;

    public a2(@NotNull a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
        this.b = new cj.c("AppStateEventProvider");
    }
}
