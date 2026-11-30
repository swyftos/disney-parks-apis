package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class sc {

    @NotNull
    public final androidx.collection.b0<ve> a;

    @NotNull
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
