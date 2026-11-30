package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJa\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b!\u0010 J\u0015\u0010#\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0015¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/DateAndParkAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;)V", "", "fragmentName", "entitlementList", "", "numOfSearchResults", "numOfGenieDays", "parkName", "", RecommenderConstants.SELECTED_DATE, "selectedStartTime", "selectedEndTime", "", "isTimeSliderToggleOn", "", "trackOnboardingSelectDateParkLoaded", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "trackChangeParkCTA", "()V", "trackSelectDateParkContinueCTA", "(Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;)V", "trackSelectAParkCTA", "trackParkSelectionCTA", "(Ljava/lang/String;J)V", "trackChangeParkSelectionCTA", "isToggledOn", "trackTimeSliderToggle", "(Z)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateAndParkAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final x time;

    @Inject
    public DateAndParkAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
    }

    public static /* synthetic */ void trackOnboardingSelectDateParkLoaded$default(DateAndParkAnalytics dateAndParkAnalytics, String str, String str2, int i, int i2, String str3, long j, Long l, Long l2, Boolean bool, int i3, Object obj) {
        if ((i3 & 64) != 0) {
            l = null;
        }
        if ((i3 & 128) != 0) {
            l2 = null;
        }
        if ((i3 & 256) != 0) {
            bool = null;
        }
        dateAndParkAnalytics.trackOnboardingSelectDateParkLoaded(str, str2, i, i2, str3, j, l, l2, bool);
    }

    public static /* synthetic */ void trackSelectDateParkContinueCTA$default(DateAndParkAnalytics dateAndParkAnalytics, String str, long j, Long l, Long l2, int i, Object obj) {
        if ((i & 4) != 0) {
            l = null;
        }
        if ((i & 8) != 0) {
            l2 = null;
        }
        dateAndParkAnalytics.trackSelectDateParkContinueCTA(str, j, l, l2);
    }

    public final void trackChangeParkCTA() {
        this.analyticsHelper.b("DatePark_ChangePark", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackChangeParkSelectionCTA(@NotNull String parkName, long selectedDate) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.analyticsHelper.b("DatePark_ChangeParkSelection", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("location", parkName), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackOnboardingSelectDateParkLoaded(@NotNull String fragmentName, @NotNull String entitlementList, int numOfSearchResults, int numOfGenieDays, @NotNull String parkName, long selectedDate, @Nullable Long selectedStartTime, @Nullable Long selectedEndTime, @Nullable Boolean isTimeSliderToggleOn) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(entitlementList, "entitlementList");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("entitlements", entitlementList), TuplesKt.to("search.results", String.valueOf(numOfSearchResults)), TuplesKt.to("geniedates.available", String.valueOf(numOfGenieDays)), TuplesKt.to("location", parkName), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (selectedStartTime != null && selectedEndTime != null) {
            mapHashMapOf.put("slider.hours", String.valueOf(this.analyticsUtils.determineSliderTimeDiff$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue())));
            mapHashMapOf.put("slider.time", this.analyticsUtils.determineAnalyticsTimeRangesDisplay$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue()));
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectdatepark", fragmentName, mapHashMapOf);
    }

    public final void trackParkSelectionCTA(@NotNull String parkName, long selectedDate) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.analyticsHelper.b("DatePark_ParkSelection", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("location", parkName), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackSelectAParkCTA() {
        this.analyticsHelper.b("DatePark_SelectPark", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackSelectDateParkContinueCTA(@NotNull String parkName, long selectedDate, @Nullable Long selectedStartTime, @Nullable Long selectedEndTime) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("location", parkName), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (selectedStartTime != null && selectedEndTime != null) {
            mapHashMapOf.put("slider.hours", String.valueOf(this.analyticsUtils.determineSliderTimeDiff$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue())));
            mapHashMapOf.put("slider.time", this.analyticsUtils.determineAnalyticsTimeRangesDisplay$recommender_lib_release(selectedStartTime.longValue(), selectedEndTime.longValue()));
        }
        this.analyticsHelper.b("DatePark_Continue", mapHashMapOf);
    }

    public final void trackTimeSliderToggle(boolean isToggledOn) {
        this.analyticsHelper.b(isToggledOn ? "DatePark_Slider_Toggle_On" : "DatePark_Slider_Toggle_Off", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
