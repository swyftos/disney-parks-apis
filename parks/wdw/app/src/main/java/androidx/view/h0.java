package androidx.view;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/lifecycle/e0;", "owner", "Landroidx/lifecycle/u$b;", "current", "next", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Landroidx/lifecycle/e0;Landroidx/lifecycle/u$b;Landroidx/lifecycle/u$b;)V", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class h0 {
    public static final void a(@Nullable e0 e0Var, @NotNull u.b bVar, @NotNull u.b bVar2) {
        Intrinsics.checkNotNullParameter(bVar, "current");
        Intrinsics.checkNotNullParameter(bVar2, "next");
        if (bVar == u.b.INITIALIZED && bVar2 == u.b.DESTROYED) {
            throw new IllegalStateException(("State must be at least '" + u.b.CREATED + "' to be moved to '" + bVar2 + "' in component " + e0Var).toString());
        }
        u.b bVar3 = u.b.DESTROYED;
        if (bVar != bVar3 || bVar == bVar2) {
            return;
        }
        throw new IllegalStateException(("State is '" + bVar3 + "' and cannot be moved to `" + bVar2 + "` in component " + e0Var).toString());
    }
}
