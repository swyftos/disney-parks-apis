package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m6 implements k3 {
    public final /* synthetic */ g9 a;

    public m6(g9 g9Var) {
        this.a = g9Var;
    }

    @Override // hk0.k3
    public final Object apply(Object obj) {
        ag it = (ag) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        g9 g9Var = this.a;
        g9Var.getClass();
        return new d8(new l2(it, g9Var));
    }
}
