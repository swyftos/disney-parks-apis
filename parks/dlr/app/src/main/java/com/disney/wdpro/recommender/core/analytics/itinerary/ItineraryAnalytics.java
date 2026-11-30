package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.RecommenderAnalyticsConstants;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J7\u0010\u001e\u001a\u00020\u00122\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\u0004\b\u001e\u0010\u001fJO\u0010#\u001a\u00020\u00122\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u0014J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0014J¡\u0002\u0010=\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u00162\u0006\u0010*\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u00102\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00162\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001a2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\u0006\u0010:\u001a\u00020\u00162\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b=\u0010>J%\u0010B\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u00162\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u0016¢\u0006\u0004\bB\u0010CJ7\u0010F\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010@\u001a\u00020\u00162\u0006\u0010A\u001a\u00020\u00162\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010\u0014J\r\u0010I\u001a\u00020\u0012¢\u0006\u0004\bI\u0010\u0014J\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010\u0014J)\u0010L\u001a\u00020\u00122\u0012\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\bL\u0010MJ9\u0010O\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u00162\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u0010\b\u0002\u00100\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001a¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00122\u0006\u0010N\u001a\u00020\u0016¢\u0006\u0004\bQ\u0010RJ5\u0010X\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u00162\u0006\u0010T\u001a\u00020S2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010U2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\bX\u0010YR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010]¨\u0006^"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", RecommenderThemerConstants.ORDER, "Lcom/disney/wdpro/recommender/core/model/SList1;", "item", "getOrderedItineraryLoadSList", "(ILcom/disney/wdpro/recommender/core/model/SList1;)Lcom/disney/wdpro/recommender/core/model/SList1;", "", "trackItineraryRefresh", "()V", "", "", "analyticsMap", "trackItineraryLoadFail", "(Ljava/util/Map;)V", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "items", "analytics", "trackChangeParksSelect", "(Ljava/util/List;Ljava/util/Map;)V", "bannerGroup", "", "itineraryDate", "trackBannerSelect", "(Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Long;)V", "trackChatWithCastMember", "trackFuturePlansSelect", "fragmentName", RecommenderThemerConstants.PARTY_SIZE, RecommenderThemerConstants.PARTY_MAKEUP, "status", "confirmation", "entitlements", "location", "userAlerts", "fulfillment", "sListItems", RecommenderConstants.SWAP_EXPERIENCE_DETAIL_ITINERARY_ID_KEY, "preferencesList", "daysRemaining", "checkInStatus", "interestList", "mustDoList", "geniePlusProductList", "", "hasGeniePlus", "currentHour", "premierPassBanner", "lightningLaneBannerDisplay", "trackItineraryLoad", "(Ljava/lang/String;Ljava/lang/Long;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "parkName", "alertTitle", "alertMessage", "trackItineraryLoadError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;", "userAlertType", "trackItineraryUserAlert", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/analytics/RecommenderAnalyticsConstants$UserAlertType;)V", "trackItineraryChangeDate", "trackItineraryEditPreferences", "trackItineraryViewMap", "analyticsContext", "trackItineraryDatePickerPeekViewOpen", "(Ljava/util/Map;Ljava/lang/String;)V", "category", "trackPreArrivalExpandList", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "trackPreArrivalCollapseList", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "slist1Builder", "analyticsProductString", "trackLocationChangeGetDirections", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/recommender/core/model/SList1$Builder;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,421:1\n1573#2:422\n1604#2,4:423\n1869#2,2:427\n*S KotlinDebug\n*F\n+ 1 ItineraryAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryAnalytics\n*L\n135#1:422\n135#1:423,4\n351#1:427,2\n*E\n"})
public final class ItineraryAnalytics {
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
    public ItineraryAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    private final SList1 getOrderedItineraryLoadSList(int order, SList1 item) {
        return new SList1(Integer.valueOf(order), item.getType(), item.getSubOrder(), item.getModuleTitle(), item.getSegmentation(), item.getOneSourceID(), item.getSection(), item.getWaitTime(), item.getSearchTime(), item.getTimeWindow(), item.getReservationCreationTime(), item.getDisplayPrice(), item.getPricePer(), null, item.getBookedEntitlementStatus(), item.getPartySizeMakeupData(), item.getConflict(), item.getConflictOneSourceId(), item.getConflictTrigger());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackBannerSelect$default(ItineraryAnalytics itineraryAnalytics, List list, Map map, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        itineraryAnalytics.trackBannerSelect(list, map, str, l);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackChangeParksSelect$default(ItineraryAnalytics itineraryAnalytics, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            list = null;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        itineraryAnalytics.trackChangeParksSelect(list, map);
    }

    public static /* synthetic */ void trackLocationChangeGetDirections$default(ItineraryAnalytics itineraryAnalytics, String str, Facility facility, SList1.Builder builder, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            builder = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        itineraryAnalytics.trackLocationChangeGetDirections(str, facility, builder, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackPreArrivalExpandList$default(ItineraryAnalytics itineraryAnalytics, String str, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            list2 = null;
        }
        itineraryAnalytics.trackPreArrivalExpandList(str, list, list2);
    }

    public final void trackBannerSelect(@Nullable List<? extends UIRecommenderItem> items, @Nullable Map<String, String> analytics, @Nullable String bannerGroup, @Nullable Long itineraryDate) {
        if (analytics == null) {
            analytics = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("contentid", "com.disney.itinerary.photopassstories"), TuplesKt.to("&&products", AnalyticsUtils.getUIRecommenderProductList$recommender_lib_release$default(this.analyticsUtils, items, Boolean.TRUE, null, 4, null)), TuplesKt.to("flow.name", "Genie_Itinerary")});
            if (itineraryDate != null) {
                long jLongValue = itineraryDate.longValue();
                analytics.put("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(jLongValue))));
                analytics.put("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(jLongValue)));
            }
        }
        String str = "ItineraryCardClick";
        if (bannerGroup != null) {
            switch (bannerGroup.hashCode()) {
                case -1503508080:
                    bannerGroup.equals(ItineraryBannerData.PPS);
                    break;
                case 2245473:
                    if (bannerGroup.equals(ItineraryBannerData.HP)) {
                        str = "MyDay:Chat";
                    }
                    break;
                case 881744416:
                    if (bannerGroup.equals("LinkEntitlements")) {
                        str = "LinkEntitlements";
                    }
                    break;
                case 1687150814:
                    if (bannerGroup.equals(ItineraryBannerData.PH)) {
                        str = "ParkHopper_SelectNextParkExp";
                    }
                    break;
            }
        }
        this.analyticsHelper.b(str, analytics);
    }

    public final void trackChangeParksSelect(@Nullable List<? extends UIRecommenderItem> items, @Nullable Map<String, String> analytics) {
        if (analytics == null) {
            analytics = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("&&products", AnalyticsUtils.getUIRecommenderProductList$recommender_lib_release$default(this.analyticsUtils, items, Boolean.TRUE, null, 4, null)), TuplesKt.to("flow.name", "Genie_Itinerary")});
        }
        this.analyticsHelper.b("ParkHopper_SelectNextParkExp", analytics);
    }

    public final void trackChatWithCastMember() {
        this.analyticsHelper.b("MyDay:Chat", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackFuturePlansSelect() {
        this.analyticsHelper.b("LinkEntitlements", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackItineraryChangeDate() {
        this.analyticsHelper.b("ChangeDate", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackItineraryDatePickerPeekViewOpen(@NotNull Map<String, String> analyticsContext, @NotNull String fragmentName) {
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("store", "Experience");
        linkedHashMap.put("entitlements", analyticsContext.getOrDefault("entitlements", ""));
        linkedHashMap.put("search.results", analyticsContext.getOrDefault("search.results", ""));
        linkedHashMap.put("location", analyticsContext.getOrDefault("location", ""));
        linkedHashMap.put("search.date", analyticsContext.getOrDefault("search.date", ""));
        linkedHashMap.put("search.windowdays", analyticsContext.getOrDefault("search.windowdays", ""));
        linkedHashMap.put("flow.name", "Genie_Itinerary");
        this.analyticsHelper.d("tools/experience/myday/selectdate", fragmentName, linkedHashMap);
    }

    public final void trackItineraryEditPreferences() {
        this.analyticsHelper.b("EditPreferences", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackItineraryLoad(@NotNull String fragmentName, @Nullable Long itineraryDate, int partySize, @NotNull String partyMakeup, @NotNull String status, @NotNull List<? extends UIRecommenderItem> items, @Nullable String confirmation, @Nullable String entitlements, @Nullable String location, @Nullable String userAlerts, @Nullable String fulfillment, @NotNull List<? extends SList1> sListItems, @Nullable String itineraryId, @Nullable List<String> preferencesList, @Nullable String daysRemaining, @Nullable String checkInStatus, @Nullable List<String> interestList, @Nullable List<String> mustDoList, @Nullable String geniePlusProductList, @Nullable Boolean hasGeniePlus, @NotNull String currentHour, @Nullable String premierPassBanner, @Nullable String lightningLaneBannerDisplay) {
        String str;
        String strValueOf;
        Intrinsics.checkNotNullParameter(fragmentName, "fragmentName");
        Intrinsics.checkNotNullParameter(partyMakeup, RecommenderThemerConstants.PARTY_MAKEUP);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(sListItems, "sListItems");
        Intrinsics.checkNotNullParameter(currentHour, "currentHour");
        String uIRecommenderProductList$recommender_lib_release$default = AnalyticsUtils.getUIRecommenderProductList$recommender_lib_release$default(this.analyticsUtils, items, null, Integer.valueOf(partySize), 2, null);
        if (geniePlusProductList != null && geniePlusProductList.length() != 0) {
            uIRecommenderProductList$recommender_lib_release$default = uIRecommenderProductList$recommender_lib_release$default.length() == 0 ? uIRecommenderProductList$recommender_lib_release$default + geniePlusProductList : uIRecommenderProductList$recommender_lib_release$default + RecommenderConstants.COMMA + geniePlusProductList;
        }
        List<? extends SList1> list = sListItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        String str2 = "";
        int i = 0;
        String str3 = "";
        for (Object obj : list) {
            String str4 = str2;
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            str3 = ((Object) str3) + getOrderedItineraryLoadSList(i2, (SList1) obj) + RecommenderConstants.COMMA;
            arrayList.add(Unit.INSTANCE);
            str2 = str4;
            i = i2;
        }
        String str5 = str2;
        String strRemoveSuffix = StringsKt.removeSuffix(str3, RecommenderConstants.COMMA);
        String strJoinWithCommas = ListExtensionsKt.joinWithCommas(preferencesList);
        String strJoinWithCommas2 = ListExtensionsKt.joinWithCommas(interestList);
        String str6 = (mustDoList != null ? Integer.valueOf(mustDoList.size()) : null) + "|" + ListExtensionsKt.joinWithCommas(mustDoList);
        if (itineraryDate != null) {
            int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(itineraryDate.longValue()));
            str = iDaysBetweenTodayAnd > 0 ? "tools/experience/myday/prearrival/list" : "tools/experience/myday/dayofarrival/list";
            strValueOf = String.valueOf(iDaysBetweenTodayAnd);
        } else {
            str = "tools/experience/myday/dayofarrival/list";
            strValueOf = null;
        }
        if (strValueOf == null) {
            strValueOf = str5;
        }
        String str7 = str;
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(itineraryDate)), TuplesKt.to("search.partysize", String.valueOf(partySize)), TuplesKt.to("current.hour", currentHour), TuplesKt.to("search.windowdays", strValueOf), TuplesKt.to("store", "Experience"), TuplesKt.to("status", status), TuplesKt.to("&&products", uIRecommenderProductList$recommender_lib_release$default), TuplesKt.to("s.list1", strRemoveSuffix), TuplesKt.to("&&events", "event209,event276,event210,event227,event228"), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (itineraryId != null) {
            mapHashMapOf.put("itinerary.id", itineraryId);
        }
        if (fulfillment != null) {
            mapHashMapOf.put("request.fulfillment", fulfillment);
        }
        if (entitlements != null) {
            mapHashMapOf.put("entitlements", entitlements);
        }
        if (confirmation != null) {
            mapHashMapOf.put("confirmation", confirmation);
        }
        if (userAlerts != null) {
            mapHashMapOf.put("user.alert", userAlerts);
        }
        if (location != null) {
            mapHashMapOf.put("location", location);
        }
        if (preferencesList != null) {
            mapHashMapOf.put("preferences.list", strJoinWithCommas);
        }
        if (daysRemaining != null) {
            mapHashMapOf.put("days.remaining", daysRemaining);
        }
        if (checkInStatus != null) {
            mapHashMapOf.put("checkin.status", checkInStatus);
        }
        if (interestList != null) {
            mapHashMapOf.put("interest.list", strJoinWithCommas2);
        }
        if (mustDoList != null) {
            mapHashMapOf.put("mustdo.list", str6);
        }
        if (premierPassBanner != null) {
            mapHashMapOf.put("PremierPassBannerDisplay", premierPassBanner);
        }
        if (lightningLaneBannerDisplay != null) {
            mapHashMapOf.put("LightningLaneBannerDisplay", lightningLaneBannerDisplay);
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", partyMakeup);
        }
        this.analyticsHelper.d(str7, fragmentName, mapHashMapOf);
    }

    public final void trackItineraryLoadError(@NotNull String parkName, @NotNull String alertTitle, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("alert.title", alertTitle), TuplesKt.to("alert.message", alertMessage)});
        if (!StringsKt.isBlank(parkName)) {
            mapHashMapOf.put("fastpass.park", parkName);
        }
        this.analyticsHelper.b("LoadError_UserAlert", mapHashMapOf);
    }

    public final void trackItineraryLoadFail(@NotNull Map<String, String> analyticsMap) {
        Intrinsics.checkNotNullParameter(analyticsMap, "analyticsMap");
        this.analyticsHelper.b("LoadError_UserAlert", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("location", analyticsMap.getOrDefault("location", "")), TuplesKt.to("link.category", "MyDay"), TuplesKt.to("alert.title", ""), TuplesKt.to("alert.message", ""), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackItineraryRefresh() {
        this.analyticsHelper.b("PullToRefresh", MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackItineraryUserAlert(@NotNull String parkName, @Nullable Long itineraryDate, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull RecommenderAnalyticsConstants.UserAlertType userAlertType) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(userAlertType, "userAlertType");
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", parkName), TuplesKt.to("user.alert", userAlertType.getValue()), TuplesKt.to("alert.title", alertTitle), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (itineraryDate != null) {
            long jLongValue = itineraryDate.longValue();
            Pair pair = TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(jLongValue))));
            mapHashMapOf.put(pair.getFirst(), pair.getSecond());
            Pair pair2 = TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(jLongValue)));
            mapHashMapOf.put(pair2.getFirst(), pair2.getSecond());
        }
        this.analyticsHelper.b("Itinerary_UserAlert", mapHashMapOf);
    }

    public final void trackItineraryViewMap() {
        this.analyticsHelper.b("ViewMap", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackLocationChangeGetDirections(@NotNull String location, @NotNull Facility facility, @Nullable SList1.Builder slist1Builder, @Nullable String analyticsProductString) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(facility, "facility");
        Pair pair = TuplesKt.to("link.category", "MyDay");
        Pair pair2 = TuplesKt.to("flow.name", "Genie_Itinerary");
        Pair pair3 = TuplesKt.to("location", location);
        Pair pair4 = TuplesKt.to("page.detailname", facility.getName());
        String id = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("onesourceid", StringsKt.split$default(id, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null).get(0)), TuplesKt.to("&&events", "event140")});
        if (slist1Builder != null) {
            mapMutableMapOf.put("s.list1", slist1Builder.build().toString());
        }
        if (analyticsProductString != null) {
            mapMutableMapOf.put("&&products", analyticsProductString);
        }
        this.analyticsHelper.b("LocationChange_GetDirections", mapMutableMapOf);
    }

    public final void trackPreArrivalCollapseList(@NotNull String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.analyticsHelper.b("PreArrival_" + category + "Collapse", MapsKt.mapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")}));
    }

    public final void trackPreArrivalExpandList(@NotNull String category, @Nullable List<? extends UIRecommenderItem> items, @Nullable List<? extends SList1> sListItems) {
        Intrinsics.checkNotNullParameter(category, "category");
        String str = "PreArrival_" + category + "Expand";
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (items != null) {
            mapMutableMapOf.put("&&products", AnalyticsUtils.getUIRecommenderProductList$recommender_lib_release$default(this.analyticsUtils, items, null, null, 6, null));
            mapMutableMapOf.put("&&events", "event140");
        }
        if (sListItems != null) {
            Iterator<T> it = sListItems.iterator();
            String str2 = "";
            while (it.hasNext()) {
                str2 = ((Object) str2) + ((SList1) it.next()) + RecommenderConstants.COMMA;
            }
            mapMutableMapOf.put("s.list1", StringsKt.removeSuffix(str2, RecommenderConstants.COMMA));
        }
        this.analyticsHelper.b(str, mapMutableMapOf);
    }
}
