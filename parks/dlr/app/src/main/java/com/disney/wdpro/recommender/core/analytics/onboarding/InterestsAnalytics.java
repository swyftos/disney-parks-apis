package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJU\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019J=\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/InterestsAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "", "trackLoadingInterests", "(Ljava/lang/String;)V", "", RecommenderThemerConstants.PARTY_SIZE, RecommenderThemerConstants.PARTY_MAKEUP, "", RecommenderConstants.SELECTED_DATE, "parkName", "interestsSize", "sList", "entitlements", "trackSelectInterestsScreenLoad", "(Ljava/lang/String;ILjava/lang/String;JLjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "categoryName", "trackSelectInterestsCategorySelected", "(ILjava/lang/String;JLjava/lang/String;ILjava/lang/String;)V", "trackSelectInterestsSkip", "(J)V", "trackSelectInterestsContinue", "(JLjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InterestsAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final x time;

    @Inject
    public InterestsAnalytics(@NotNull x xVar, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    public static /* synthetic */ void trackSelectInterestsScreenLoad$default(InterestsAnalytics interestsAnalytics, String str, int i, String str2, long j, String str3, int i2, String str4, String str5, int i3, Object obj) {
        if ((i3 & 64) != 0) {
            str4 = null;
        }
        if ((i3 & 128) != 0) {
            str5 = null;
        }
        interestsAnalytics.trackSelectInterestsScreenLoad(str, i, str2, j, str3, i2, str4, str5);
    }

    public final void trackLoadingInterests(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadinginterests", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackSelectInterestsCategorySelected(int partySize, @NotNull String partyMakeup, long selectedDate, @NotNull String parkName, int interestsSize, @NotNull String categoryName) {
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("location", parkName), TuplesKt.to("search.results", String.valueOf(interestsSize)), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b(StringsKt.replace$default("SelectInterests_CategorySelect_[CAT]", "[CAT]", categoryName, false, 4, (Object) null), mapHashMapOf);
    }

    public final void trackSelectInterestsContinue(long selectedDate, @NotNull String parkName, @Nullable String sList) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("location", parkName), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (sList != null) {
            mapHashMapOf.put("s.list1", sList);
        }
        this.analyticsHelper.b("SelectInterests_Continue", mapHashMapOf);
    }

    public final void trackSelectInterestsScreenLoad(@NotNull String fragmentName, int partySize, @NotNull String partyMakeup, long selectedDate, @NotNull String parkName, int interestsSize, @Nullable String sList, @Nullable String entitlements) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("location", parkName), TuplesKt.to("search.results", String.valueOf(interestsSize)), TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (entitlements != null) {
            mapHashMapOf.put("entitlements", entitlements);
        }
        if (sList != null) {
            mapHashMapOf.put("s.list1", sList);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectinterests", fragmentName, mapHashMapOf);
    }

    public final void trackSelectInterestsSkip(long selectedDate) {
        this.analyticsHelper.b("SelectInterests_Skip", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
