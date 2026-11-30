package b9;

import android.view.View;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", "Lb9/d;", "navigationEventDispatcherOwner", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroid/view/View;Lb9/d;)V", "a", "(Landroid/view/View;)Lb9/d;", "navigationevent"}, k = 2, mv = {2, 0, 0}, xi = 48)
@JvmName(name = "ViewTreeNavigationEventDispatcherOwner")
public final class r {
    @JvmName(name = "get")
    @Nullable
    public static final d a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        while (view != null) {
            Object tag = view.getTag(q.view_tree_navigation_event_dispatcher_owner);
            d dVar = tag instanceof d ? (d) tag : null;
            if (dVar != null) {
                return dVar;
            }
            Object objA = b5.b.a(view);
            view = objA instanceof View ? (View) objA : null;
        }
        return null;
    }

    @JvmName(name = "set")
    public static final void b(@NotNull View view, @Nullable d dVar) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(q.view_tree_navigation_event_dispatcher_owner, dVar);
    }
}
