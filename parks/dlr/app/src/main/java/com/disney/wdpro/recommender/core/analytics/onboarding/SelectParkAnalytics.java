package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.StringUtils;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J=\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001dJE\u0010#\u001a\u00020\f2\u0006\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u001fJ\u001d\u0010&\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\f¢\u0006\u0004\b(\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;)V", "", "fragmentName", "", "trackLoadingPark", "(Ljava/lang/String;)V", "", RecommenderThemerConstants.PARTY_SIZE, "trackLoadingEligibility", "(Ljava/lang/String;I)V", "location", "", "date", "selectedStartTime", "selectedEndTime", "trackParkLoaded", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)V", "", "on", "trackParkHopToggle", "(Z)V", "trackParkHoppingChangePark", "()V", "trackParkTimeToggle", "parkhopper", "timeRange", "trackParkContinue", "(ZLjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)V", "trackSelectPark", "trackSelectParkPeekLoaded", "(Ljava/lang/String;Ljava/lang/String;)V", "trackParkhoppingPeakChangePark", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SelectParkAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final x time;

    @Inject
    public SelectParkAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
    }

    public static /* synthetic */ void trackParkContinue$default(SelectParkAnalytics selectParkAnalytics, boolean z, String str, String str2, long j, Long l, Long l2, int i, Object obj) {
        if ((i & 16) != 0) {
            l = null;
        }
        if ((i & 32) != 0) {
            l2 = null;
        }
        selectParkAnalytics.trackParkContinue(z, str, str2, j, l, l2);
    }

    public static /* synthetic */ void trackParkLoaded$default(SelectParkAnalytics selectParkAnalytics, String str, String str2, long j, Long l, Long l2, int i, Object obj) {
        if ((i & 8) != 0) {
            l = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        selectParkAnalytics.trackParkLoaded(str, str2, j, l, l2);
    }

    public final void trackLoadingEligibility(@NotNull String fragmentName, int partySize) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/buildmyday/loadingeligibility", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "gexp"), TuplesKt.to("search.partysize", String.valueOf(partySize))}));
    }

    public final void trackLoadingPark(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingpark", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackParkContinue(boolean parkhopper, @NotNull String timeRange, @NotNull String location, long date, @Nullable Long selectedStartTime, @Nullable Long selectedEndTime) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.time", timeRange), TuplesKt.to("location", location), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (parkhopper) {
            mapHashMapOf.put("parkhopper", StringUtils.STRING_ONE);
        }
        if (selectedStartTime != null && selectedEndTime != null) {
            mapHashMapOf.put("slider.hours", String.valueOf(this.analyticsUtils.determineSliderTimeDiff$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue())));
            mapHashMapOf.put("slider.time", this.analyticsUtils.determineAnalyticsTimeRangesDisplay$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue()));
        }
        this.analyticsHelper.b("ParkHopping_Continue", mapHashMapOf);
    }

    public final void trackParkHopToggle(boolean on) {
        this.analyticsHelper.b(on ? "ParkHopping_Toggle_On" : "ParkHopping_Toggle_Off", MapsKt.mapOf(TuplesKt.to("link.category", "BuildMyDay")));
    }

    public final void trackParkHoppingChangePark() {
        this.analyticsHelper.b("ParkHopping_ChangePark", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackParkLoaded(@NotNull String fragmentName, @NotNull String location, long date, @Nullable Long selectedStartTime, @Nullable Long selectedEndTime) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(location, "location");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("location", location), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date)))), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (selectedStartTime != null && selectedEndTime != null) {
            mapHashMapOf.put("slider.hours", String.valueOf(this.analyticsUtils.determineSliderTimeDiff$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue())));
            mapHashMapOf.put("slider.time", this.analyticsUtils.determineAnalyticsTimeRangesDisplay$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue()));
        }
        this.analyticsHelper.d("tools/experience/buildmyday/parkhopping", fragmentName, mapHashMapOf);
    }

    public final void trackParkTimeToggle(boolean on) {
        this.analyticsHelper.b(on ? "ParkHopping_Select_SpecificTime" : "ParkHopping_Select_AllDay", MapsKt.mapOf(TuplesKt.to("link.category", "BuildMyDay")));
    }

    public final void trackParkhoppingPeakChangePark() {
        this.analyticsHelper.b("ParkHoppingPeek_ChangePark", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackSelectPark() {
        this.analyticsHelper.b("ParkHopping_SelectPark", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackSelectParkPeekLoaded(@NotNull String fragmentName, @NotNull String location) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(location, "location");
        this.analyticsHelper.d("tools/buildmyday/parkhopping/selectparkpeek", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("location", location), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
