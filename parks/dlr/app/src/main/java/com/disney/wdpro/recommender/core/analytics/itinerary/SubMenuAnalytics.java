package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.database.dto.model.AnalyticBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtilsKt;
import com.disney.wdpro.recommender.core.analytics.RecommenderAnalyticsConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.SubMenuAnalytics;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ%\u0010 \u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\"\u0010\u001aJ#\u0010%\u001a\u00020\u00182\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010#¢\u0006\u0004\b%\u0010&J]\u00105\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010)\u001a\u00020\u00102\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/2\b\u00101\u001a\u0004\u0018\u00010\u00102\b\u00102\u001a\u0004\u0018\u00010\u00102\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b7\u0010\u001cJ\u001d\u00108\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b8\u0010\u001aJ\u0015\u00109\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b9\u0010\u001cJ\u0015\u0010;\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u0012¢\u0006\u0004\b;\u0010<J\r\u0010=\u001a\u00020\u0018¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b?\u0010<J\u0015\u0010@\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b@\u0010<J\u0015\u0010A\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bA\u0010<J\u0015\u0010B\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\bB\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010H¨\u0006I"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "", "action", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;", "passType", "buildAnalyticsAction", "(Ljava/lang/String;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "item", "", "trackItinerarySubmenuItemClick", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "trackItineraryGetDirectionsSubmenuItemClick", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "trackItineraryItemCardRemoval", "fragmentName", "parkName", "trackItineraryItemRemovalError", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "trackItinerarySubmenuViewParty", "", "itemAnalytics", "trackItineraryRedeem", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$Analytics;", "featureAnalytics", "location", "", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guestsInParty", "", RecommenderConstants.SELECTED_DATE, "", "hasOnboarded", "geniePlusBannerState", "geniePlusSalesStartTime", "", "itemIndex", "trackGeniePlusFeatureClick", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData$Analytics;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;I)V", "trackItineraryMarkRecommendationComplete", "trackItineraryMarkRecommendationCompleteDialog", "trackItineraryModifyPlan", "analyticsPassType", "trackOnModify", "(Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$AnalyticsPassType;)V", "trackOnPartySectionAction", "()V", "trackModifyPlanAction", "trackShowPartyAction", "trackPhotopassLensesAction", "trackPhotoPassPhotoAction", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubMenuAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubMenuAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/SubMenuAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
public final class SubMenuAnalytics {
    public static final int $stable = 8;

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final AnalyticsUtils analyticsUtils;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public SubMenuAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull RecommenderThemer recommenderThemer, @NotNull DestinationCode destinationCode, @NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "linkedGuestUtils");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.recommenderThemer = recommenderThemer;
        this.destinationCode = destinationCode;
        this.linkedGuestUtils = linkedGuestUtils;
    }

    private final String buildAnalyticsAction(String action, DestinationCode destinationCode, RecommenderAnalyticsConstants.AnalyticsPassType passType) {
        String lowerCase = StringUtils.getThemedString(action, MapsKt.mapOf(new Pair[]{TuplesKt.to("park", destinationCode == DestinationCode.WDW ? RecommenderConstants.WDW : RecommenderConstants.DLR), TuplesKt.to("pass_type", passType.getValue())})).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trackItineraryModifyPlan$lambda$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return "";
    }

    public final void trackGeniePlusFeatureClick(@Nullable GeniePlusFeaturePeekViewData.Analytics featureAnalytics, @NotNull String location, @NotNull List<? extends Guest> guestsInParty, @Nullable Long selectedDate, @Nullable Boolean hasOnboarded, @Nullable String geniePlusBannerState, @Nullable String geniePlusSalesStartTime, int itemIndex) {
        String title;
        AnalyticBannerData analytics;
        AnalyticBannerData analytics2;
        AnalyticBannerData analytics3;
        String type;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(guestsInParty, "guestsInParty");
        if (featureAnalytics == null) {
            return;
        }
        String str = Intrinsics.areEqual(hasOnboarded, Boolean.TRUE) ? "GEXP:Onboarded|" : "GEXP:NotOnboarded|";
        ItineraryBannerData geniePlusBannerStateData = this.recommenderThemer.getGeniePlusBannerStateData(geniePlusBannerState);
        String conflict = null;
        SList1.ItinerarySListType itinerarySListTypeValueOf = (geniePlusBannerStateData == null || (analytics3 = geniePlusBannerStateData.getAnalytics()) == null || (type = analytics3.getType()) == null) ? null : SList1.ItinerarySListType.valueOf(type);
        String module = (geniePlusBannerStateData == null || (analytics2 = geniePlusBannerStateData.getAnalytics()) == null) ? null : analytics2.getModule();
        if (geniePlusBannerStateData != null && (analytics = geniePlusBannerStateData.getAnalytics()) != null) {
            conflict = analytics.getConflict();
        }
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (geniePlusBannerStateData == null || (title = geniePlusBannerStateData.getTitle()) == null) {
            title = "";
        }
        String str2 = itemIndex + RecommenderConstants.COLON + itinerarySListTypeValueOf + RecommenderConstants.COLON + module + "::1::" + recommenderThemer.getThemedString(title, MapsKt.mapOf(TuplesKt.to("time", geniePlusSalesStartTime != null ? geniePlusSalesStartTime : ""))) + "::::::::::::" + conflict;
        Pair<Integer, String> partyInfo$recommender_lib_release = this.analyticsUtils.formatPartyInfo$recommender_lib_release(guestsInParty);
        Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", location), TuplesKt.to("contentid", featureAnalytics.getContentId()), TuplesKt.to("status", str), TuplesKt.to("party.size", String.valueOf(((Number) partyInfo$recommender_lib_release.component1()).intValue())), TuplesKt.to("party.makeup", (String) partyInfo$recommender_lib_release.component2()), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(selectedDate)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, selectedDate))), TuplesKt.to("s.list1", str2), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (featureAnalytics.getAction().length() > 0) {
            this.analyticsHelper.b(featureAnalytics.getAction(), mapMapOf);
        }
    }

    public final void trackItineraryGetDirectionsSubmenuItemClick(@NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String str = analyticsContext.get("&&products");
            if (str != null) {
                analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
            }
            linkedHashMap.put("link.category", "MyDay");
            linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
            linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            linkedHashMap.put("&&products", analyticsContext.getOrDefault("&&products", ""));
            linkedHashMap.put("s.list1", analyticsContext.getOrDefault("s.list1", ""));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
            this.analyticsHelper.b("GetDirections", linkedHashMap);
        }
    }

    public final void trackItineraryItemCardRemoval(@NotNull String action, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String str = analyticsContext.get("&&products");
            if (str != null) {
            }
            linkedHashMap.put("link.category", "MyDay");
            linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
            linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
            linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            linkedHashMap.put("search.window", analyticsContext.getOrDefault("search.window", ""));
            linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
            linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
            linkedHashMap.put("search.time", analyticsContext.getOrDefault("search.time", ""));
            linkedHashMap.put("&&events", analyticsContext.getOrDefault("&&events", ""));
            linkedHashMap.put("s.list1", this.analyticsUtils.makeSListString$recommender_lib_release(item));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
        }
        this.analyticsHelper.b(action, linkedHashMap);
    }

    public final void trackItineraryItemRemovalError(@NotNull String fragmentName, @NotNull String parkName, @NotNull UIRecommenderItem item) {
        String strReplace$default;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String str = analyticsContext.get("&&products");
            if (str != null) {
                analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
            }
            linkedHashMap.put("location", parkName);
            linkedHashMap.put("status", analyticsContext.getOrDefault("status", ""));
            linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            linkedHashMap.put("store", "Experience");
            linkedHashMap.put("search.partysize", analyticsContext.getOrDefault("party.size", ""));
            if (this.destinationCode == DestinationCode.WDW) {
                linkedHashMap.put("party.makeup", analyticsContext.getOrDefault("party.makeup", ""));
            }
            String orDefault = analyticsContext.getOrDefault("search.window", null);
            if (orDefault != null && (!StringsKt.isBlank(orDefault))) {
                linkedHashMap.put("search.window", orDefault);
            }
            linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
            linkedHashMap.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, item.getStartDate())));
            String startTime = item.getStartTime();
            if (startTime == null || (strReplace$default = StringsKt.replace$default(startTime, RecommenderConstants.SPACE, "", false, 4, (Object) null)) == null) {
                strReplace$default = "";
            }
            linkedHashMap.put("search.time", strReplace$default);
            linkedHashMap.put("entitysubtype", analyticsContext.getOrDefault("entitysubtype", ""));
            linkedHashMap.put("&&products", analyticsContext.getOrDefault("&&products", ""));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
        }
        this.analyticsHelper.d("tools/experience/myday/removeexperience/error", fragmentName, linkedHashMap);
    }

    public final void trackItineraryMarkRecommendationComplete(@NotNull UIRecommenderItem item) {
        SList1.Builder builder;
        SList1 sList1Build;
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            return;
        }
        String str = analyticsContext.get("&&products");
        String strUpdateEventsSection$recommender_lib_release = str != null ? this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true) : null;
        String str2 = "EllipsisCTA:" + this.recommenderThemer.getString(MerlinStringType.ItinerarySubmenuMarkRecommendationCompleteDescription);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "MyDay");
        linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
        linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
        linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
        if (strUpdateEventsSection$recommender_lib_release == null) {
            strUpdateEventsSection$recommender_lib_release = "";
        }
        linkedHashMap.put("&&products", strUpdateEventsSection$recommender_lib_release);
        linkedHashMap.put("&&events", this.analyticsUtils.getEventsString$recommender_lib_release(item));
        linkedHashMap.put("link.type", str2);
        linkedHashMap.put("contentid", analyticsContext.getOrDefault("contentid", ""));
        linkedHashMap.put("status", analyticsContext.getOrDefault("status", ""));
        linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
        linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
        linkedHashMap.put("entitysubtype", analyticsContext.getOrDefault("entitysubtype", ""));
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        List<SList1.Builder> sListItems = item.getSListItems();
        if (sListItems != null && (builder = (SList1.Builder) CollectionsKt.getOrNull(sListItems, 0)) != null && (sList1Build = builder.build()) != null) {
            linkedHashMap.put("s.list1", sList1Build.toString());
        }
        String str3 = analyticsContext.get("search.window");
        if (str3 != null) {
            linkedHashMap.put("search.window", str3);
        }
        String str4 = analyticsContext.get("search.time");
        if (str4 != null) {
            linkedHashMap.put("search.time", str4);
        }
        this.analyticsHelper.b("CompletedActivity", linkedHashMap);
    }

    public final void trackItineraryMarkRecommendationCompleteDialog(@NotNull String action, @NotNull UIRecommenderItem item) {
        SList1.Builder builder;
        SList1 sList1Build;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null) {
            return;
        }
        String str = analyticsContext.get("&&products");
        String strUpdateEventsSection$recommender_lib_release = str != null ? this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (strUpdateEventsSection$recommender_lib_release == null) {
            strUpdateEventsSection$recommender_lib_release = "";
        }
        linkedHashMap.put("&&products", strUpdateEventsSection$recommender_lib_release);
        linkedHashMap.put("link.category", "MyDay");
        linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
        linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
        linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
        linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
        linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
        linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
        linkedHashMap.put("entitysubtype", analyticsContext.getOrDefault("entitysubtype", ""));
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        String str2 = analyticsContext.get("search.window");
        if (str2 != null) {
            linkedHashMap.put("search.window", str2);
        }
        String str3 = analyticsContext.get("search.time");
        if (str3 != null) {
            linkedHashMap.put("search.time", str3);
        }
        List<SList1.Builder> sListItems = item.getSListItems();
        if (sListItems != null && (builder = (SList1.Builder) CollectionsKt.getOrNull(sListItems, 0)) != null && (sList1Build = builder.build()) != null) {
            linkedHashMap.put("s.list1", sList1Build.toString());
        }
        this.analyticsHelper.b(action, linkedHashMap);
    }

    public final void trackItineraryModifyPlan(@NotNull UIRecommenderItem item) {
        Map mapCopyOrDefault;
        Map mutableMap;
        SList1.Builder builder;
        SList1 sList1Build;
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext == null || (mapCopyOrDefault = AnalyticsUtilsKt.copyOrDefault(analyticsContext, new String[]{"link.category", "location", "page.detailname", "onesourceid", "&&products", "&&events", "link.type", "contentid", "search.window", "search.date", "search.windowdays", "search.time", "status", "entitysubtype", "s.list1", "flow.name"}, new Function1() { // from class: l50.f
            public final Object invoke(Object obj) {
                return SubMenuAnalytics.trackItineraryModifyPlan$lambda$0((String) obj);
            }
        })) == null || (mutableMap = MapsKt.toMutableMap(mapCopyOrDefault)) == null) {
            return;
        }
        List<SList1.Builder> sListItems = item.getSListItems();
        if (sListItems != null && (builder = (SList1.Builder) CollectionsKt.getOrNull(sListItems, 0)) != null && (sList1Build = builder.build()) != null) {
            mutableMap.put("s.list1", sList1Build.toString());
        }
        mutableMap.put("link.type", "EllipsisCTA:" + this.recommenderThemer.getString(MerlinStringType.ItinerarySubmenuModifyPlanDescription));
        mutableMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.b("ModifyPlan", mutableMap);
    }

    public final void trackItineraryRedeem(@Nullable Map<String, String> itemAnalytics) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (itemAnalytics != null) {
            String str = itemAnalytics.get("&&products");
            if (str != null) {
            }
            linkedHashMap.put("link.category", "MyDay");
            linkedHashMap.put("location", itemAnalytics.getOrDefault("location", ""));
            linkedHashMap.put("page.detailname", itemAnalytics.getOrDefault("page.detailname", ""));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
        }
        this.analyticsHelper.b("AccessRedemptionBarcode", linkedHashMap);
    }

    public final void trackItinerarySubmenuItemClick(@NotNull String action, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String str = analyticsContext.get("&&products");
            if (str != null) {
                analyticsContext.put("&&products", this.analyticsUtils.updateEventsSection$recommender_lib_release(item, str, false, true));
            }
            linkedHashMap.put("link.category", "MyDay");
            linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
            linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
            linkedHashMap.put("&&products", analyticsContext.getOrDefault("&&products", ""));
            linkedHashMap.put("search.window", analyticsContext.getOrDefault("search.window", ""));
            linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
            linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
            linkedHashMap.put("search.time", analyticsContext.getOrDefault("search.time", ""));
            linkedHashMap.put("s.list1", this.analyticsUtils.makeSListString$recommender_lib_release(item));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
            linkedHashMap.put("&&events", analyticsContext.getOrDefault("&&events", ""));
            this.analyticsHelper.b(action, linkedHashMap);
        }
    }

    public final void trackItinerarySubmenuViewParty(@NotNull String fragmentName, @NotNull UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String str = analyticsContext.get("&&products");
            if (str != null) {
            }
            linkedHashMap.put("search.partysize", analyticsContext.getOrDefault("party.size", ""));
            if (this.destinationCode == DestinationCode.WDW) {
                linkedHashMap.put("party.makeup", analyticsContext.getOrDefault("party.makeup", ""));
            }
            linkedHashMap.put("search.window", analyticsContext.getOrDefault("search.window", ""));
            linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
            linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
            linkedHashMap.put("search.time", analyticsContext.getOrDefault("search.time", ""));
            linkedHashMap.put("store", "Experience");
            linkedHashMap.put("status", analyticsContext.getOrDefault("status", ""));
            linkedHashMap.put("entitysubtype", analyticsContext.getOrDefault("entitysubtype", ""));
            linkedHashMap.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
            linkedHashMap.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
            linkedHashMap.put("&&events", analyticsContext.getOrDefault("&&events", ""));
            linkedHashMap.put("s.list1", this.analyticsUtils.makeSListString$recommender_lib_release(item));
            linkedHashMap.put("flow.name", "Genie_Itinerary");
        }
        this.analyticsHelper.d("tools/experience/myday/partyview", fragmentName, linkedHashMap);
    }

    public final void trackModifyPlanAction(@NotNull RecommenderAnalyticsConstants.AnalyticsPassType passType) {
        Intrinsics.checkNotNullParameter(passType, "passType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", "MyDay"));
        this.analyticsHelper.b(buildAnalyticsAction("[park]_experience_myday_[pass_type]_modification_click", this.destinationCode, passType), mapMapOf);
    }

    public final void trackOnModify(@NotNull RecommenderAnalyticsConstants.AnalyticsPassType analyticsPassType) {
        Intrinsics.checkNotNullParameter(analyticsPassType, "analyticsPassType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", "MyDay"));
        this.analyticsHelper.b(buildAnalyticsAction("[park]_experience_myday_[pass_type]_modification_click", this.destinationCode, analyticsPassType), mapMapOf);
    }

    public final void trackOnPartySectionAction() {
        this.analyticsHelper.b(this.destinationCode == DestinationCode.WDW ? "wdw_experience_myday_multipass_book_click" : "dlr_experience_myday_multipass_book_click", MapsKt.mapOf(TuplesKt.to("link.category", "MyDay")));
    }

    public final void trackPhotoPassPhotoAction(@NotNull RecommenderAnalyticsConstants.AnalyticsPassType passType) {
        Intrinsics.checkNotNullParameter(passType, "passType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", "MyDay"));
        this.analyticsHelper.b(buildAnalyticsAction("[park]_experience_myday_[pass_type]_photopassphoto_click", this.destinationCode, passType), mapMapOf);
    }

    public final void trackPhotopassLensesAction(@NotNull RecommenderAnalyticsConstants.AnalyticsPassType passType) {
        Intrinsics.checkNotNullParameter(passType, "passType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", "MyDay"));
        this.analyticsHelper.b(buildAnalyticsAction("[park]_experience_myday_[pass_type]_photopasslenses_click", this.destinationCode, passType), mapMapOf);
    }

    public final void trackShowPartyAction(@NotNull RecommenderAnalyticsConstants.AnalyticsPassType passType) {
        Intrinsics.checkNotNullParameter(passType, "passType");
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("link.category", "MyDay"));
        this.analyticsHelper.b(buildAnalyticsAction("[park]_experience_myday_[pass_type]_showparty_click", this.destinationCode, passType), mapMapOf);
    }
}
