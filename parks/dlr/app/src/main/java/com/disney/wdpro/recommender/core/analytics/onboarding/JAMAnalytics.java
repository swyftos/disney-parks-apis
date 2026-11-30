package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.service.business.DestinationCode;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJA\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/JAMAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "", RecommenderThemerConstants.PARTY_SIZE, "ineligibleNum", "", "date", "location", "queueName", "", "trackJamLoaded", "(Ljava/lang/String;IILjava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "conflictType", "conflictMessage", "numGuestsInBucket", "trackJamRemoveGuest", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "partyMakeUp", "trackJamContinue", "(ILjava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JAMAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final x time;

    @Inject
    public JAMAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    public static /* synthetic */ void trackJamContinue$default(JAMAnalytics jAMAnalytics, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        jAMAnalytics.trackJamContinue(i, str, str2);
    }

    public static /* synthetic */ void trackJamLoaded$default(JAMAnalytics jAMAnalytics, String str, int i, int i2, Long l, String str2, String str3, int i3, Object obj) {
        if ((i3 & 32) != 0) {
            str3 = "";
        }
        jAMAnalytics.trackJamLoaded(str, i, i2, l, str2, str3);
    }

    public static /* synthetic */ void trackJamRemoveGuest$default(JAMAnalytics jAMAnalytics, String str, String str2, int i, String str3, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str3 = "";
        }
        jAMAnalytics.trackJamRemoveGuest(str, str2, i, str3);
    }

    public final void trackJamContinue(int partySize, @NotNull String partyMakeUp, @NotNull String queueName) {
        Intrinsics.checkNotNullParameter(partyMakeUp, "partyMakeUp");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("page.detailname", queueName), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeUp);
        }
        this.analyticsHelper.b("NSFAllSet_Continue", mapHashMapOf);
    }

    public final void trackJamLoaded(@NotNull String fragmentName, int partySize, int ineligibleNum, @Nullable Long date, @NotNull String location, @NotNull String queueName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("total.partysize", String.valueOf(partySize)), TuplesKt.to("page.detailname", queueName), TuplesKt.to("vq.eligibility", "Eligible:" + (partySize - ineligibleNum) + ",Ineligible:" + ineligibleNum), TuplesKt.to("store", "Experience"), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(date)), TuplesKt.to("location", location), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (date != null) {
            mapHashMapOf.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(date.longValue()))));
        }
        this.analyticsHelper.d("tools/experience/buildmyday/notsofast", fragmentName, mapHashMapOf);
    }

    public final void trackJamRemoveGuest(@NotNull String conflictType, @NotNull String conflictMessage, int numGuestsInBucket, @NotNull String queueName) {
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.analyticsHelper.b("RemoveGuest", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("user.alert", conflictType), TuplesKt.to("page.detailname", queueName), TuplesKt.to("alert.title", "NoEnter:" + numGuestsInBucket), TuplesKt.to("alert.message", conflictMessage), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
