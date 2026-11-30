package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class m4 implements k3 {
    public final /* synthetic */ a8 a;

    public m4(a8 a8Var) {
        this.a = a8Var;
    }

    @Override // hk0.k3
    public final Object apply(Object obj) {
        f6 it = (f6) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        a8 a8Var = this.a;
        a8Var.getClass();
        return new d8(new g2(a8Var, it));
    }
}
