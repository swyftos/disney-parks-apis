package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.StringUtils;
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
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J?\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010 \u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010#J\u0015\u0010%\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b%\u0010&J5\u0010*\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010.R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00102¨\u00063"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/GeniePlusAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "", "fragmentName", "", "trackGeniePlusLoadingScreen", "(Ljava/lang/String;)V", "", RecommenderThemerConstants.PARTY_SIZE, "", RecommenderConstants.SELECTED_DATE, RecommenderThemerConstants.PARTY_MAKEUP, "entitlements", "", "price", "trackGeniePlusScreenLoaded", "(Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;Ljava/lang/Float;)V", "parkName", "discoverySource", "entitySubtype", "trackGeniePlusPurchase", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackGeniePlusSkip", "()V", "trackGeniePlusTermsAndConditions", "trackGeniePlusSeeEligibleExperiences", "(J)V", "", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "eligibleAttractions", "trackGeniePlusEligibleAttractionsLoaded", "(Ljava/lang/String;JI[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;)V", "trackGeniePlusTermsAndConditionsLoad", "(Ljava/lang/String;J)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeniePlusAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public GeniePlusAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
        this.recommenderThemer = recommenderThemer;
    }

    public final void trackGeniePlusEligibleAttractionsLoaded(@NotNull String fragmentName, long selectedDate, int partySize, @Nullable NextAvailEAExperience[] eligibleAttractions) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/geniepluspurchase/eligibleattractions", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("&&products", this.analyticsUtils.getEligibleAttractionsProductString$recommender_lib_release(eligibleAttractions, partySize)), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }

    public final void trackGeniePlusLoadingScreen(@NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/loadinggenieplus", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackGeniePlusPurchase(long selectedDate, @NotNull String parkName, @NotNull String discoverySource, @NotNull String entitySubtype) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(discoverySource, "discoverySource");
        Intrinsics.checkNotNullParameter(entitySubtype, "entitySubtype");
        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate));
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.windowdays", String.valueOf(iDaysBetweenTodayAnd)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("location", parkName), TuplesKt.to("discovery.source", discoverySource), TuplesKt.to("cart.open", StringUtils.STRING_ONE), TuplesKt.to("cart.add", StringUtils.STRING_ONE), TuplesKt.to("search.time", AnalyticsUtils.searchTimeFormat$recommender_lib_release$default(this.analyticsUtils, null, 1, null)), TuplesKt.to("ticket.type", "genieplus"), TuplesKt.to("flow.name", "Genie_Onboarding"), TuplesKt.to("contentid", this.recommenderThemer.getString(MerlinStringType.GetGeniePlusCardLickContextId)), TuplesKt.to("entitysubtype", entitySubtype)});
        if (iDaysBetweenTodayAnd == 0) {
            mapHashMapOf.put("search.window", StringUtils.STRING_ZERO);
        }
        this.analyticsHelper.b("SelectGeniePlusPurchase_Purchase", mapHashMapOf);
    }

    public final void trackGeniePlusScreenLoaded(@NotNull String fragmentName, int partySize, long selectedDate, @NotNull String partyMakeup, @NotNull String entitlements, @Nullable Float price) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(entitlements, "entitlements");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("party.makeup", partyMakeup), TuplesKt.to("&&events", "event140,event276"), TuplesKt.to("entitlements", entitlements), TuplesKt.to("&&products", "gplus;entitlementpurchase;" + partySize + ";;event140=1|event276=" + (price != null ? (int) price.floatValue() : 0) + ";eVar36=standard:Other|eVar104=" + partySize), TuplesKt.to("flow.name", "Genie_Onboarding")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d("tools/experience/buildmyday/selectgeniepluspurchase", fragmentName, mapHashMapOf);
    }

    public final void trackGeniePlusSeeEligibleExperiences(long selectedDate) {
        this.analyticsHelper.b("SelectGeniePlus_SeeEligibleExp", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("flow.name", "Genie_Plus_Purchase")}));
    }

    public final void trackGeniePlusSkip() {
        this.analyticsHelper.b("SelectGeniePlusPurchase_Skip", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackGeniePlusTermsAndConditions() {
        this.analyticsHelper.b("SelectGeniePlusPurchase_TermsandConditions", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "BuildMyDay"), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }

    public final void trackGeniePlusTermsAndConditionsLoad(@NotNull String fragmentName, long selectedDate) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        this.analyticsHelper.d("tools/experience/buildmyday/geniepluspurchase/termsandconditions", fragmentName, MapsKt.hashMapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(selectedDate))), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(selectedDate)))), TuplesKt.to("flow.name", "Genie_Onboarding")}));
    }
}
