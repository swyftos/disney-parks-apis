package androidx.view;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0015\u0010\u0004\u001a\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/e0;", "Landroidx/lifecycle/x;", "a", "(Landroidx/lifecycle/e0;)Landroidx/lifecycle/x;", "lifecycleScope", "lifecycle-common"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f0 {
    @NotNull
    public static final x a(@NotNull e0 e0Var) {
        Intrinsics.checkNotNullParameter(e0Var, "<this>");
        return c0.a(e0Var.getLifecycle());
    }
}
