package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/e;", "", "layoutId", "b", "(Landroidx/compose/ui/e;Ljava/lang/Object;)Landroidx/compose/ui/e;", "Lx2/c0;", "a", "(Lx2/c0;)Ljava/lang/Object;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class i {
    @Nullable
    public static final Object a(@NotNull x2.c0 c0Var) {
        Object objG = c0Var.g();
        x2.u uVar = objG instanceof x2.u ? (x2.u) objG : null;
        if (uVar != null) {
            return uVar.getLayoutId();
        }
        return null;
    }

    @NotNull
    public static final androidx.compose.ui.e b(@NotNull androidx.compose.ui.e eVar, @NotNull Object obj) {
        return eVar.then(new LayoutIdElement(obj));
    }
}
