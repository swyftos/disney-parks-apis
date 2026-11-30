package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a2 {
    public final a9 a;
    public final aj.c b;

    public a2(a9 a9Var) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        this.a = a9Var;
        this.b = new aj.c("AppStateEventProvider");
    }
}
