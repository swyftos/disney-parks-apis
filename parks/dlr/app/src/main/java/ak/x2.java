package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class x2 {

    @NotNull
    public final a9 a;

    @NotNull
    public final gj.t b;

    @NotNull
    public final ah c;

    public x2(@NotNull a9 a9Var, @NotNull gj.t tVar, @NotNull ah ahVar) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        Intrinsics.checkNotNullParameter(ahVar, "configuration");
        this.a = a9Var;
        this.b = tVar;
        this.c = ahVar;
    }
}
