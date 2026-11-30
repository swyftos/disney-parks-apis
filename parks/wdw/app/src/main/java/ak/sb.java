package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class sb {

    @NotNull
    public final a9 a;

    public sb(@NotNull a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
    }

    public final void a(@NotNull fc fcVar) {
        Intrinsics.checkNotNullParameter(fcVar, "newEvent");
        a9 a9Var = this.a;
        synchronized (a9Var) {
            Intrinsics.checkNotNullParameter(fcVar, "event");
            a9Var.a.add(fcVar);
        }
    }
}
