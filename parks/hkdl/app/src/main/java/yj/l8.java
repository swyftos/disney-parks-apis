package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class l8 {
    public final a9 a;

    public l8(a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
    }

    public final void a(c7 c7Var) {
        Intrinsics.checkNotNullParameter(c7Var, "newEvent");
        a9 a9Var = this.a;
        synchronized (a9Var) {
            Intrinsics.checkNotNullParameter(c7Var, "event");
            a9Var.a.add(c7Var);
        }
    }
}
