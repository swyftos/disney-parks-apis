package qo;

import android.content.Context;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.facilityui.fragments.detail.q;
import com.google.common.collect.t1;
import gp.x;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yo.PerformancesItem;
import yo.t;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lqo/a;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/analytics/k;Landroid/content/Context;)V", "", "name", "", "a", "(Ljava/lang/String;)V", "Lyo/t;", "facetItem", "b", "(Lyo/t;)V", "Lyo/b0;", "performancesItem", "c", "(Lyo/b0;)V", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Companion", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    public static final String FINDER_DETAIL_EXTRA_MAGIC_HOURS = "ExtraMagicHours";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final Context context;

    @Inject
    public a(@NotNull k kVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.analyticsHelper = kVar;
        this.context = context;
    }

    private final void a(String name) {
        this.analyticsHelper.e(FINDER_DETAIL_EXTRA_MAGIC_HOURS, new Map.Entry[]{t1.m(OlciAnalyticsUtils.LINK_CATEGORY_KEY, "Finder"), t1.m(OlciAnalyticsUtils.PAGE_DETAIL_NAME_KEY, name)});
    }

    public final void b(@Nullable t facetItem) {
        q finderDetailViewModel;
        x xVarN;
        a((facetItem == null || (finderDetailViewModel = facetItem.getFinderDetailViewModel()) == null || (xVarN = finderDetailViewModel.n()) == null) ? null : xVarN.getName());
    }

    public final void c(@Nullable PerformancesItem performancesItem) {
        q finderDetailViewModel;
        x xVarN;
        a((performancesItem == null || (finderDetailViewModel = performancesItem.getFinderDetailViewModel()) == null || (xVarN = finderDetailViewModel.n()) == null) ? null : xVarN.getName());
    }
}
