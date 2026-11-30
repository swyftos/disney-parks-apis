package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class sb {
    public final a9 a;

    public sb(a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
    }

    public final void a(fc fcVar) {
        Intrinsics.checkNotNullParameter(fcVar, "newEvent");
        a9 a9Var = this.a;
        synchronized (a9Var) {
            Intrinsics.checkNotNullParameter(fcVar, "event");
            a9Var.a.add(fcVar);
        }
    }
}
