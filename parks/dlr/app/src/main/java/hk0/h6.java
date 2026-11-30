package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h6 implements k3 {
    public final /* synthetic */ a8 a;

    public h6(a8 a8Var) {
        this.a = a8Var;
    }

    @Override // hk0.k3
    public final Object apply(Object obj) {
        bk codecInputData = (bk) obj;
        Intrinsics.checkNotNullParameter(codecInputData, "codecInputData");
        return new d8(new j5(this.a, codecInputData));
    }
}
