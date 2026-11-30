package com.disney.wdpro.recommender.core.analytics.itinerary;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderBundleBannerAnalyticsConstants;", "", "<init>", "()V", "KEY_CONTENT_ID", "", "CONTENT_ID", "PREMIER_CONTENT_ID", "DAY_OF_TYPE", "PRE_ARRIVAL_TYPE", "PURCHASE_TYPE", "PRE_AVAILABLE_TYPE", "RES_AVAILABLE_TYPE", "RES_FULL_TYPE", "RECOMMENDATION_SECTION", "BOOKED_SECTION", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderBundleBannerAnalyticsConstants {
    public static final int $stable = 0;

    @NotNull
    public static final String BOOKED_SECTION = "Booked";

    @NotNull
    public static final String CONTENT_ID = "com.disney.itinerary.lightninglaneoffer";

    @NotNull
    public static final String DAY_OF_TYPE = "RA|LL_DO_";

    @NotNull
    public static final RecommenderBundleBannerAnalyticsConstants INSTANCE = new RecommenderBundleBannerAnalyticsConstants();

    @NotNull
    public static final String KEY_CONTENT_ID = "content.id";

    @NotNull
    public static final String PREMIER_CONTENT_ID = "com.disney.itinerary.premierpassoffer";

    @NotNull
    public static final String PRE_ARRIVAL_TYPE = "RA|LL_PA_";

    @NotNull
    public static final String PRE_AVAILABLE_TYPE = "PREAVAIL";

    @NotNull
    public static final String PURCHASE_TYPE = "PURCH";

    @NotNull
    public static final String RECOMMENDATION_SECTION = "Recommendation";

    @NotNull
    public static final String RES_AVAILABLE_TYPE = "RESAVAIL";

    @NotNull
    public static final String RES_FULL_TYPE = "RESFULL";

    private RecommenderBundleBannerAnalyticsConstants() {
    }
}
