package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x7 implements l7 {
    public final l7[] a;

    public x7(l7... l7VarArr) {
        Intrinsics.checkNotNullParameter(l7VarArr, "resolvers");
        this.a = l7VarArr;
    }

    @Override // yj.l7
    public final j0 a(dl dlVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(dlVar, "gestureTarget");
        l7[] l7VarArr = this.a;
        for (int i3 = 0; i3 < 2; i3++) {
            j0 j0VarA = l7VarArr[i3].a(dlVar, i, i2);
            if (j0VarA != null) {
                return j0VarA;
            }
        }
        return null;
    }
}
