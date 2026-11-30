package zj;

import androidx.view.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class b {
    public b(@NotNull a.C0343a c0343a, @NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(c0343a, "lifecycleProvider");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(this, "listener");
        Intrinsics.checkNotNullParameter(e0Var, "lifecycleOwner");
        new a(c0343a.a, e0Var, this, new a.b());
    }
}
