package com.disney.wdpro.opp.dine.analytics;

import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/analytics/OfferDetailsScreenAnalyticsManager;", "", "Lmp/r;", "offerDetailsScreenAnalytics", "<init>", "(Lmp/r;)V", "", "promoUuid", "", "trackStatePromotionDetails", "(Ljava/lang/String;)V", "Lmp/r;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OfferDetailsScreenAnalyticsManager {
    public static final int $stable = r.$stable;

    @NotNull
    private final r offerDetailsScreenAnalytics;

    @Inject
    public OfferDetailsScreenAnalyticsManager(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "offerDetailsScreenAnalytics");
        this.offerDetailsScreenAnalytics = rVar;
    }

    public final void trackStatePromotionDetails(@NotNull String promoUuid) {
        Intrinsics.checkNotNullParameter(promoUuid, "promoUuid");
        this.offerDetailsScreenAnalytics.d(new r.a(promoUuid));
    }
}
