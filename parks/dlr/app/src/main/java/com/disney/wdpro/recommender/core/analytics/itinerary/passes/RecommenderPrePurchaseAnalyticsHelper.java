package com.disney.wdpro.recommender.core.analytics.itinerary.passes;

import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;", "", "<init>", "()V", "buildAnalyticsListValue", "", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderPrePurchaseAnalyticsHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String ANALYTICS_CONTEXT = "LightningLane";

    @NotNull
    private static final String ANALYTICS_SEGMENT_ID = "Selling";

    @NotNull
    private static final String ANALYTICS_TYPE = "Contextual";

    @Inject
    public RecommenderPrePurchaseAnalyticsHelper() {
    }

    @NotNull
    public final String buildAnalyticsListValue() {
        return "Contextual:LightningLane:Selling";
    }
}
