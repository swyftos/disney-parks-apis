package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.eligible_experiences.analytics;

import com.disney.wdpro.analytics.k;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/eligible_experiences/analytics/OrionGeniePlusV2EligibleExperiencesAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "trackActionSwipeClose", "()V", "Lcom/disney/wdpro/analytics/k;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionGeniePlusV2EligibleExperiencesAnalyticsHelper {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @Inject
    public OrionGeniePlusV2EligibleExperiencesAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    public final void trackActionSwipeClose() {
        this.analyticsHelper.b(OrionGeniePlusV2EligibleExperiencesAnalyticsConstants.ACTION_ELIGIBLE_EXPERIENCES_SWIPE_CLOSE, MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "GeniePlusPurchase"), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }
}
