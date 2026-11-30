package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J=\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010 \u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/GuestPreferencesAnalytics;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "", "fragmentName", "", "trackLoadingPreferences", "(Ljava/lang/String;)V", "", RecommenderThemerConstants.PARTY_SIZE, "partyMakeUp", "", "date", "location", "entitlements", "trackPreferencesLoaded", "(Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "trackPreferencesSelectHeightConsiderations", "()V", "trackPreferencesSelectShowAccessibility", "", "isHeightSelected", "isAccessibilitySelected", "trackPreferencesContinue", "(JLjava/lang/String;ZZ)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GuestPreferencesAnalytics {

    @NotNull
    public static final String LINK_TYPE_ACCESSIBILITY = ":Accessibility";

    @NotNull
    public static final String LINK_TYPE_HEIGHT = "Height:";

    @NotNull
    public static final String LINK_TYPE_HEIGHT_ACCESSIBILITY = "Height:Accessibility";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public GuestPreferencesAnalytics(@NotNull k kVar, @NotNull n nVar, @NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        this.analyticsHelper = kVar;
        this.parkAppConfiguration = nVar;
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
    }

    public final void trackLoadingPreferences(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingintpref", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackPreferencesContinue(long date, @NotNull String location, boolean isHeightSelected, boolean isAccessibilitySelected) {
        String str;
        Intrinsics.checkNotNullParameter(location, "location");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date));
        if (isHeightSelected && isAccessibilitySelected) {
            str = LINK_TYPE_HEIGHT_ACCESSIBILITY;
        } else if (isHeightSelected || isAccessibilitySelected) {
            str = isHeightSelected ? LINK_TYPE_HEIGHT : LINK_TYPE_ACCESSIBILITY;
        } else {
            str = null;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("location", location), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (str != null) {
            mapMutableMapOf.put("link.type", str);
        }
        this.analyticsHelper.b("SelectPreferences", mapMutableMapOf);
    }

    public final void trackPreferencesLoaded(@NotNull String fragmentName, int partySize, @NotNull String partyMakeUp, long date, @NotNull String location, @NotNull String entitlements) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(date))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date)))), TuplesKt.to("location", location), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("entitlements", entitlements)});
        if (Intrinsics.areEqual(this.parkAppConfiguration.h(), RecommenderConstants.WDW)) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectpreferences", fragmentName, mapHashMapOf);
    }

    public final void trackPreferencesSelectHeightConsiderations() {
        this.analyticsHelper.b("Preferences_SelectHeight", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay")}));
    }

    public final void trackPreferencesSelectShowAccessibility() {
        this.analyticsHelper.b("Preferences_SelectAccessibility", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay")}));
    }
}
