package bl;

import android.view.View;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Lbl/h;", "", "Landroid/view/View;", TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW, "Lkotlin/Function0;", "", "onDispose", "<init>", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", "a", "Landroid/view/View;", "b", "()Landroid/view/View;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final View view;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function0<Unit> onDispose;

    public h(@NotNull View view, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, TicketSalesAnalyticsConstants.TICKET_SALES_KEY_VIEW);
        Intrinsics.checkNotNullParameter(function0, "onDispose");
        this.view = view;
        this.onDispose = function0;
    }

    @NotNull
    public final Function0<Unit> a() {
        return this.onDispose;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final View getView() {
        return this.view;
    }
}
