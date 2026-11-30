package androidx.view;

import android.view.View;
import b5.b;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z5.e;

/* JADX INFO: renamed from: androidx.lifecycle.z1, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Landroidx/lifecycle/x1;", "viewModelStoreOwner", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/view/View;Landroidx/lifecycle/x1;)V", "a", "(Landroid/view/View;)Landroidx/lifecycle/x1;", "lifecycle-viewmodel"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeViewModelStoreOwner")
public final class C0350z1 {
    @JvmName(name = "get")
    @Nullable
    public static final x1 a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(e.view_tree_view_model_store_owner);
            x1 x1Var = tag instanceof x1 ? (x1) tag : null;
            if (x1Var != null) {
                return x1Var;
            }
            Object objA = b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@NotNull View view, @Nullable x1 x1Var) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(e.view_tree_view_model_store_owner, x1Var);
    }
}
