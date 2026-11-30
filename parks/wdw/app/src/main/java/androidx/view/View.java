package androidx.view;

import b5.b;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y5.a;

/* JADX INFO: renamed from: androidx.lifecycle.y1, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/e0;", "lifecycleOwner", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/view/View;Landroidx/lifecycle/e0;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/e0;", "lifecycle-runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeLifecycleOwner")
public final class View {
    @JvmName(name = "get")
    @Nullable
    public static final e0 a(@NotNull android.view.View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(a.view_tree_lifecycle_owner);
            e0 e0Var = tag instanceof e0 ? (e0) tag : null;
            if (e0Var != null) {
                return e0Var;
            }
            Object objA = b.a(view);
            view = objA instanceof android.view.View ? (android.view.View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@NotNull android.view.View view, @Nullable e0 e0Var) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(a.view_tree_lifecycle_owner, e0Var);
    }
}
