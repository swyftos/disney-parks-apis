package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class l8 {

    @NotNull
    public final a9 a;

    public l8(@NotNull a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
    }

    public final void a(@NotNull c7 c7Var) {
        Intrinsics.checkNotNullParameter(c7Var, "newEvent");
        a9 a9Var = this.a;
        synchronized (a9Var) {
            Intrinsics.checkNotNullParameter(c7Var, "event");
            a9Var.a.add(c7Var);
        }
    }
}
