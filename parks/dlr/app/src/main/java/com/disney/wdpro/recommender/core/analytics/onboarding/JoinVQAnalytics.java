package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Date;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J[\u0010\u001f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 JE\u0010%\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010$\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u001d\u0010'\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010,¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "", RecommenderConstants.SELECTED_DATE, "", "trackJoinVirtualQueuesLoadingScreen", "(Ljava/lang/String;J)V", "trackNoJoinVirtualQueuesLoadingScreen", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/recommender/services/model/IQueue;", "virtualQueues", "", RecommenderThemerConstants.PARTY_SIZE, "parkName", RecommenderThemerConstants.PARTY_MAKEUP, "entitlementsString", "viewType", "sList1", "trackJoinVirtualQueuesLoaded", "(Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/IQueue;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "virtualQueue", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "queueType", "trackJoinVirtualQueueSelect", "(Lcom/disney/wdpro/recommender/services/model/IQueue;Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;)V", "trackJoinVirtualQueue_Skip", "(JLjava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoinVQAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVQAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,166:1\n13805#2,2:167\n*S KotlinDebug\n*F\n+ 1 JoinVQAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics\n*L\n66#1:167,2\n*E\n"})
public final class JoinVQAnalytics {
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
    public JoinVQAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    public final void trackJoinVirtualQueueSelect(@NotNull IQueue virtualQueue, @NotNull Facility facility, @NotNull String parkName, long selectedDate, int partySize, @NotNull String queueType, @NotNull String partyMakeup) {
        Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(queueType, "queueType");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        String strH = this.time.h(new Date(selectedDate), "MM/dd/yyyy");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        String ancestorLand = facility.getAncestorLand();
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        String id = facility.getId();
        if (id == null) {
            id = "";
        }
        Integer waitTime = virtualQueue.getWaitTime();
        int iIntValue = waitTime != null ? waitTime.intValue() : 0;
        String name = virtualQueue.getName();
        String joinVQProductString$recommender_lib_release = analyticsUtils.getJoinVQProductString$recommender_lib_release(id, partySize, true, true, false, iIntValue, name == null ? "" : name);
        Pair pair = TuplesKt.to("link.category", "BuildMyDay");
        Pair pair2 = TuplesKt.to("search.date", strH);
        Pair pair3 = TuplesKt.to("search.partysize", String.valueOf(partySize));
        String id2 = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair, pair2, pair3, TuplesKt.to("onesourceid", StringsKt.split$default(id2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0)), TuplesKt.to("location", parkName), TuplesKt.to("page.detailname", String.valueOf(virtualQueue.getName())), TuplesKt.to("entitysubtype", ancestorLand), TuplesKt.to("filter.experience", queueType), TuplesKt.to("&&events", "event209,event140"), TuplesKt.to("&&products", joinVQProductString$recommender_lib_release), TuplesKt.to("discovery.source", "Onboarding"), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.b("SelectQueue_Start", mapHashMapOf);
    }

    public final void trackJoinVirtualQueue_Skip(long selectedDate, @NotNull String parkName) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.analyticsHelper.b("SelectQueue_NotNow", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("location", parkName), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackJoinVirtualQueuesLoaded(@NotNull String fragmentName, @NotNull IQueue[] virtualQueues, int partySize, long selectedDate, @NotNull String parkName, @NotNull String partyMakeup, @NotNull String entitlementsString, @NotNull String viewType, @NotNull String sList1) {
        IQueue[] iQueueArr = virtualQueues;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(iQueueArr, "virtualQueues");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(entitlementsString, "entitlementsString");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(sList1, "sList1");
        String strH = this.time.h(new Date(selectedDate), "MM/dd/yyyy");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        int length = iQueueArr.length;
        String str = "";
        int i = 0;
        while (i < length) {
            IQueue iQueue = iQueueArr[i];
            AnalyticsUtils analyticsUtils = this.analyticsUtils;
            String externalDefinitionId = iQueue.getExternalDefinitionId();
            String str2 = externalDefinitionId == null ? "" : externalDefinitionId;
            Integer waitTime = iQueue.getWaitTime();
            int iIntValue = waitTime != null ? waitTime.intValue() : 0;
            String name = iQueue.getName();
            str = ((Object) str) + analyticsUtils.getJoinVQProductString$recommender_lib_release(str2, partySize, true, true, false, iIntValue, name == null ? "" : name) + RecommenderConstants.COMMA;
            i++;
            iQueueArr = virtualQueues;
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("store", "Experience"), TuplesKt.to("view.type", viewType), TuplesKt.to("search.date", strH), TuplesKt.to("location", parkName), TuplesKt.to("&&events", "event209,event140"), TuplesKt.to("&&products", StringsKt.removeSuffix(str, RecommenderConstants.COMMA)), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("entitlements", entitlementsString), TuplesKt.to("s.list1", sList1), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectvirtualqueue", fragmentName, mapHashMapOf);
    }

    public final void trackJoinVirtualQueuesLoadingScreen(@NotNull String fragmentName, long selectedDate) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingvq", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.date", this.time.h(new Date(selectedDate), "MM/dd/yyyy")), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackNoJoinVirtualQueuesLoadingScreen(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingnoavailvq", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
