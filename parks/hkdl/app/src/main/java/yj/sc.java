package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class sc {
    public final androidx.collection.b0<ve> a;
    public final androidx.collection.b0<ve> b;

    public sc(int i) {
        androidx.collection.b0<ve> b0Var = new androidx.collection.b0<>();
        androidx.collection.b0<ve> b0Var2 = new androidx.collection.b0<>();
        Intrinsics.checkNotNullParameter(b0Var, "previousFrameBitmapHashes");
        Intrinsics.checkNotNullParameter(b0Var2, "nextFrameBitmapHashes");
        this.a = b0Var;
        this.b = b0Var2;
    }
}
