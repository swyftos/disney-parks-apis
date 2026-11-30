package com.disney.wdpro.recommender.core.analytics.onboarding;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.IEAExperience;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J£\u0001\u0010$\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\f2\b\b\u0002\u0010 \u001a\u00020\f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%Ju\u0010/\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010\f2\b\u0010,\u001a\u0004\u0018\u00010)2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b/\u00100J'\u00101\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "fragmentName", "", "trackGetEAExperiencesLoadingScreen", "(Ljava/lang/String;)V", "trackNoEAExperiencesLoadingScreen", "stateName", "", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "eaExperiences", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "nextAvailEAExperiences", "uEAExperiences", "nextUAvailEAExperiences", "", RecommenderThemerConstants.PARTY_SIZE, RecommenderThemerConstants.PARTY_MAKEUP, "", RecommenderConstants.SELECTED_DATE, "parkName", "source", "entitlements", "section", "partySizeMakeup", "trackJoinEAExperiencesLoaded", "(Ljava/lang/String;Ljava/lang/String;[Lcom/disney/wdpro/recommender/services/model/IEAExperience;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Lcom/disney/wdpro/recommender/services/model/IEAExperience;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "productSku", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "", "totalPrice", "waitTimeOrReturnTime", "pricePerPerson", "searchTime", "sList1", "trackEAExperienceSelect", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Ljava/lang/String;ILjava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "trackEAExperienceSkip", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEAExperiencesAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EAExperiencesAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,172:1\n1#2:173\n827#3:174\n855#3,2:175\n827#3:177\n855#3,2:178\n*S KotlinDebug\n*F\n+ 1 EAExperiencesAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/onboarding/EAExperiencesAnalytics\n*L\n75#1:174\n75#1:175,2\n84#1:177\n84#1:178,2\n*E\n"})
public final class EAExperiencesAnalytics {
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
    public EAExperiencesAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    public static /* synthetic */ void trackEAExperienceSelect$default(EAExperiencesAnalytics eAExperiencesAnalytics, String str, String str2, Facility facility, String str3, int i, Float f, String str4, Float f2, Long l, String str5, String str6, int i2, Object obj) {
        if ((i2 & 512) != 0) {
            str5 = null;
        }
        if ((i2 & RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE) != 0) {
            str6 = null;
        }
        eAExperiencesAnalytics.trackEAExperienceSelect(str, str2, facility, str3, i, f, str4, f2, l, str5, str6);
    }

    public final void trackEAExperienceSelect(@NotNull String stateName, @NotNull String productSku, @NotNull Facility facility, @NotNull String parkName, int partySize, @Nullable Float totalPrice, @Nullable String waitTimeOrReturnTime, @Nullable Float pricePerPerson, @Nullable Long selectedDate, @Nullable String searchTime, @Nullable String sList1) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(productSku, "productSku");
        Intrinsics.checkNotNullParameter(facility, "facility");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("location", parkName), TuplesKt.to("discovery.source", "Onboarding"), TuplesKt.to("&&events", "event140,event276"), TuplesKt.to("&&products", AnalyticsUtils.getEAProductString$recommender_lib_release$default(analyticsUtils, productSku, id, partySize, totalPrice, true, true, pricePerPerson, waitTimeOrReturnTime, null, 256, null)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, selectedDate))), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(selectedDate)), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (searchTime != null) {
            mapMutableMapOf.put("search.time", searchTime);
        }
        if (sList1 != null) {
            mapMutableMapOf.put("s.list1", sList1);
        }
        this.analyticsHelper.b(stateName, mapMutableMapOf);
    }

    public final void trackEAExperienceSkip(@NotNull String stateName, @Nullable Long selectedDate, @NotNull String parkName) {
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        this.analyticsHelper.b(stateName, MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, selectedDate))), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(selectedDate)), TuplesKt.to("location", parkName), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackGetEAExperiencesLoadingScreen(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingexpaccess", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackJoinEAExperiencesLoaded(@NotNull String stateName, @NotNull String fragmentName, @Nullable IEAExperience[] eaExperiences, @Nullable NextAvailEAExperience[] nextAvailEAExperiences, @Nullable IEAExperience[] uEAExperiences, @Nullable NextAvailEAExperience[] nextUAvailEAExperiences, int partySize, @NotNull String partyMakeup, long selectedDate, @NotNull String parkName, @NotNull String source, @Nullable String entitlements, @NotNull String section, @NotNull String partySizeMakeup) {
        String str;
        String sListFromNextEAAvailableExperiences$recommender_lib_release;
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(section, "section");
        Intrinsics.checkNotNullParameter(partySizeMakeup, "partySizeMakeup");
        String strH = this.time.h(new Date(selectedDate), "MM/dd/yyyy");
        List listListOf = CollectionsKt.listOf(new String[]{eaExperiences != null ? this.analyticsUtils.getProductListFromEaExperiences$recommender_lib_release(partySize, eaExperiences) : null, uEAExperiences != null ? this.analyticsUtils.getProductListFromEaExperiences$recommender_lib_release(partySize, uEAExperiences) : null, nextAvailEAExperiences != null ? this.analyticsUtils.getProductListFromNextEAvailableExperiences$recommender_lib_release(partySize, nextAvailEAExperiences) : null, nextUAvailEAExperiences != null ? this.analyticsUtils.getProductListFromNextEAvailableExperiences$recommender_lib_release(partySize, nextUAvailEAExperiences) : null});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            String str2 = (String) obj;
            if (str2 != null && str2.length() != 0) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String sListFromEAExperiences$recommender_lib_release = eaExperiences != null ? this.analyticsUtils.getSListFromEAExperiences$recommender_lib_release(eaExperiences, section, partySizeMakeup) : null;
        String sListFromUEAExperiences$recommender_lib_release = uEAExperiences != null ? this.analyticsUtils.getSListFromUEAExperiences$recommender_lib_release(uEAExperiences, section, partySizeMakeup) : null;
        if (nextAvailEAExperiences != null) {
            str = null;
            sListFromNextEAAvailableExperiences$recommender_lib_release = this.analyticsUtils.getSListFromNextEAAvailableExperiences$recommender_lib_release(nextAvailEAExperiences, section, partySizeMakeup, null);
        } else {
            str = null;
            sListFromNextEAAvailableExperiences$recommender_lib_release = null;
        }
        List listListOf2 = CollectionsKt.listOf(new String[]{sListFromEAExperiences$recommender_lib_release, sListFromUEAExperiences$recommender_lib_release, sListFromNextEAAvailableExperiences$recommender_lib_release, nextUAvailEAExperiences != null ? this.analyticsUtils.getSListFromNextEAUAvailableExperiences$recommender_lib_release(nextUAvailEAExperiences, section, partySizeMakeup) : str});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listListOf2) {
            String str3 = (String) obj2;
            if (str3 != null && str3.length() != 0) {
                arrayList2.add(obj2);
            }
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("search.date", strH), TuplesKt.to("location", parkName), TuplesKt.to("discovery.source", source), TuplesKt.to("s.list1", CollectionsKt.joinToString$default(arrayList2, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)), TuplesKt.to("&&events", "event140,event276"), TuplesKt.to("&&products", strJoinToString$default), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (entitlements != null) {
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapMutableMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d(stateName, fragmentName, mapMutableMapOf);
    }

    public final void trackNoEAExperiencesLoadingScreen(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadingnoavailexpaccess", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
