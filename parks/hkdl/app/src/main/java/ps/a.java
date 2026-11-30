package ps;

import android.content.Context;
import au.x;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.common.collect.v0;
import ft.PerformancesItem;
import ft.t;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.j;
import zs.n;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lps/a;", "", "Lqm/j;", "analyticsHelper", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "<init>", "(Lqm/j;Landroid/content/Context;)V", "", "name", "", "c", "(Ljava/lang/String;)V", "Lft/t;", "facetItem", "a", "(Lft/t;)V", "Lft/b0;", "performancesItem", "b", "(Lft/b0;)V", "Lqm/j;", "getAnalyticsHelper", "()Lqm/j;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final j analyticsHelper;
    private final Context context;

    @Inject
    public a(j jVar, Context context) {
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.analyticsHelper = jVar;
        this.context = context;
    }

    private final void c(String name) {
        this.analyticsHelper.e("ExtraMagicHours", v0.k("link.category", "Finder"), v0.k("page.detailname", name));
    }

    public final void a(t facetItem) {
        n finderDetailViewModel;
        x xVarN;
        c((facetItem == null || (finderDetailViewModel = facetItem.getFinderDetailViewModel()) == null || (xVarN = finderDetailViewModel.n()) == null) ? null : xVarN.getName());
    }

    public final void b(PerformancesItem performancesItem) {
        n finderDetailViewModel;
        x xVarN;
        c((performancesItem == null || (finderDetailViewModel = performancesItem.getFinderDetailViewModel()) == null || (xVarN = finderDetailViewModel.n()) == null) ? null : xVarN.getName());
    }
}
