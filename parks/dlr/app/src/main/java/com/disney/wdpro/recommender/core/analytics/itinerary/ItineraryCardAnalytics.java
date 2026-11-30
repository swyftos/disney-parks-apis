package com.disney.wdpro.recommender.core.analytics.itinerary;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FacilityExtensionKt;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u0010\u0010\u0011J?\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u0010\u0010\u001dJ9\u0010 \u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b \u0010!J9\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\r2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\"\u0010!JC\u0010%\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010#2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "", "analyticsContext", "", "trackItineraryCardClick", "(Ljava/util/Map;)V", "", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "items", "", "itineraryDate", "parkName", "activityType", "status", "trackItineraryMustDosCardClick", "(Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "item", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "guests", "trackParkPassAdapter", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "trackResortStayAdapter", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "trackExpeditedAccessAdapter", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;Ljava/lang/Long;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/service/business/DestinationCode;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryCardAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryCardAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,321:1\n1869#2,2:322\n1869#2,2:336\n1869#2,2:338\n158#3,6:324\n158#3,6:330\n*S KotlinDebug\n*F\n+ 1 ItineraryCardAnalytics.kt\ncom/disney/wdpro/recommender/core/analytics/itinerary/ItineraryCardAnalytics\n*L\n41#1:322,2\n130#1:336,2\n287#1:338,2\n88#1:324,6\n114#1:330,6\n*E\n"})
public final class ItineraryCardAnalytics {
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
    public ItineraryCardAnalytics(@NotNull x xVar, @NotNull AnalyticsUtils analyticsUtils, @NotNull k kVar, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(analyticsUtils, "analyticsUtils");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.time = xVar;
        this.analyticsUtils = analyticsUtils;
        this.analyticsHelper = kVar;
        this.destinationCode = destinationCode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackExpeditedAccessAdapter$default(ItineraryCardAnalytics itineraryCardAnalytics, String str, Facility facility, List list, Long l, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        itineraryCardAnalytics.trackExpeditedAccessAdapter(str, facility, list, l, uIRecommenderItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackParkPassAdapter$default(ItineraryCardAnalytics itineraryCardAnalytics, String str, List list, Long l, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        itineraryCardAnalytics.trackParkPassAdapter(str, list, l, uIRecommenderItem);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackResortStayAdapter$default(ItineraryCardAnalytics itineraryCardAnalytics, String str, List list, Long l, UIRecommenderItem uIRecommenderItem, int i, Object obj) {
        if ((i & 2) != 0) {
            list = null;
        }
        itineraryCardAnalytics.trackResortStayAdapter(str, list, l, uIRecommenderItem);
    }

    public final void trackExpeditedAccessAdapter(@NotNull String parkName, @Nullable Facility facility, @Nullable List<? extends Guest> guests, @Nullable Long itineraryDate, @NotNull UIRecommenderItem item) {
        int iIntValue;
        Object second;
        String str;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(item, "item");
        String str2 = "";
        if (guests != null) {
            Pair<Integer, String> partyInfo$recommender_lib_release = this.analyticsUtils.formatPartyInfo$recommender_lib_release(guests);
            iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
        } else {
            iIntValue = 0;
            second = "";
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", parkName), TuplesKt.to("s.list1", this.analyticsUtils.generateItinerarySListString$recommender_lib_release(item)), TuplesKt.to("party.size", String.valueOf(iIntValue)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(itineraryDate)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, itineraryDate))), TuplesKt.to("discovery.source", "Itinerary"), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (facility != null) {
            mapHashMapOf.put("page.detailname", facility.getName());
            mapHashMapOf.put("onesourceid", FacilityExtensionKt.getOneSourceId(facility));
        }
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", second);
        }
        List<UIRecommenderItem.StatusInfo> footers = item.getFooters();
        if (footers != null) {
            str = "";
            for (UIRecommenderItem.StatusInfo statusInfo : footers) {
                str2 = ((Object) str2) + statusInfo.getUserAlertAnalyticsType() + RecommenderConstants.COMMA;
                str = ((Object) str) + statusInfo.getDescription() + RecommenderConstants.COMMA;
            }
        } else {
            str = "";
        }
        mapHashMapOf.put("user.alert", StringsKt.removeSuffix(str2, RecommenderConstants.COMMA));
        mapHashMapOf.put("alert.message", StringsKt.removeSuffix(str, RecommenderConstants.COMMA));
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String orDefault = analyticsContext.getOrDefault("link.type", null);
            if (orDefault != null) {
                mapHashMapOf.put("link.type", orDefault);
            }
            String orDefault2 = analyticsContext.getOrDefault("contentid", null);
            if (orDefault2 != null) {
                mapHashMapOf.put("contentid", orDefault2);
            }
            String orDefault3 = analyticsContext.getOrDefault("&&products", null);
            if (orDefault3 != null) {
                mapHashMapOf.put("&&products", orDefault3);
            }
            String orDefault4 = analyticsContext.getOrDefault("status", null);
            if (orDefault4 != null) {
                mapHashMapOf.put("status", orDefault4);
            }
            String orDefault5 = analyticsContext.getOrDefault("search.window", null);
            if (orDefault5 != null) {
                mapHashMapOf.put("search.window", orDefault5);
            }
            String orDefault6 = analyticsContext.getOrDefault("search.time", null);
            if (orDefault6 != null) {
                mapHashMapOf.put("search.time", orDefault6);
            }
        }
        trackItineraryCardClick(mapHashMapOf);
    }

    public final void trackItineraryCardClick(@NotNull Map<String, String> analyticsContext) {
        Intrinsics.checkNotNullParameter(analyticsContext, "analyticsContext");
        this.analyticsHelper.b("ItineraryCardClick", analyticsContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackItineraryMustDosCardClick(@NotNull List<? extends UIRecommenderItem> items, @Nullable Long itineraryDate, @NotNull String parkName, @Nullable String activityType, @NotNull String status) {
        String name;
        String str;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(status, "status");
        String uIRecommenderProductList$recommender_lib_release$default = AnalyticsUtils.getUIRecommenderProductList$recommender_lib_release$default(this.analyticsUtils, items, Boolean.TRUE, null, 4, null);
        Iterator<T> it = items.iterator();
        String str2 = "";
        String str3 = "";
        while (it.hasNext()) {
            str3 = ((Object) str3) + this.analyticsUtils.generateItinerarySListString$recommender_lib_release((UIRecommenderItem) it.next()) + RecommenderConstants.COMMA;
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", parkName), TuplesKt.to("&&products", uIRecommenderProductList$recommender_lib_release$default), TuplesKt.to("status", status), TuplesKt.to("s.list1", StringsKt.removeSuffix(str3, RecommenderConstants.COMMA)), TuplesKt.to("flow.name", "Genie_Itinerary")});
        UIRecommenderItem uIRecommenderItem = items.get(0);
        Map<String, String> analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null && (str = analyticsContext.get("link.type")) != null) {
            mapMutableMapOf.put("link.type", str);
        }
        if (items.size() <= 1) {
            Facility facility = uIRecommenderItem.getFacility();
            if (facility != null && (name = facility.getName()) != null) {
                str2 = name;
            }
        } else if (activityType != null) {
            str2 = activityType;
        }
        mapMutableMapOf.put("page.detailname", str2);
        if (itineraryDate != null) {
            long jLongValue = itineraryDate.longValue();
            Pair pair = TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, Long.valueOf(jLongValue))));
            mapMutableMapOf.put(pair.getFirst(), pair.getSecond());
            Pair pair2 = TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(Long.valueOf(jLongValue)));
            mapMutableMapOf.put(pair2.getFirst(), pair2.getSecond());
        }
        trackItineraryCardClick((Map<String, String>) mapMutableMapOf);
    }

    public final void trackParkPassAdapter(@NotNull String parkName, @Nullable List<? extends Guest> guests, @Nullable Long itineraryDate, @NotNull UIRecommenderItem item) {
        int iIntValue;
        Object second;
        String sourceId;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(item, "item");
        if (guests != null) {
            Pair<Integer, String> partyInfo$recommender_lib_release = this.analyticsUtils.formatPartyInfo$recommender_lib_release(guests);
            iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
        } else {
            iIntValue = 0;
            second = "";
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", parkName), TuplesKt.to("party.size", String.valueOf(iIntValue)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(itineraryDate)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, itineraryDate))), TuplesKt.to("s.list1", this.analyticsUtils.generateItinerarySListString$recommender_lib_release(item)), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", second);
        }
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem != null && (sourceId = itineraryItem.getSourceId()) != null) {
            mapHashMapOf.put("&&products", "adm;" + sourceId + ";1;0.00");
        }
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String orDefault = analyticsContext.getOrDefault("link.type", null);
            if (orDefault != null) {
                mapHashMapOf.put("link.type", orDefault);
            }
            String orDefault2 = analyticsContext.getOrDefault("contentid", null);
            if (orDefault2 != null) {
                mapHashMapOf.put("contentid", orDefault2);
            }
            mapHashMapOf.put("page.detailname", analyticsContext.getOrDefault("page.detailname", ""));
            mapHashMapOf.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
            String orDefault3 = analyticsContext.getOrDefault("status", null);
            if (orDefault3 != null) {
                mapHashMapOf.put("status", orDefault3);
            }
        }
        trackItineraryCardClick(mapHashMapOf);
    }

    public final void trackResortStayAdapter(@NotNull String parkName, @Nullable List<? extends Guest> guests, @Nullable Long itineraryDate, @NotNull UIRecommenderItem item) {
        int iIntValue;
        Object second;
        UIRecommenderItem uIRecommenderItem;
        Resort resort;
        String confirmationNumber;
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(item, "item");
        if (guests != null) {
            Pair<Integer, String> partyInfo$recommender_lib_release = this.analyticsUtils.formatPartyInfo$recommender_lib_release(guests);
            iIntValue = ((Number) partyInfo$recommender_lib_release.getFirst()).intValue();
            second = partyInfo$recommender_lib_release.getSecond();
        } else {
            iIntValue = 0;
            second = "";
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", "MyDay"), TuplesKt.to("location", parkName), TuplesKt.to("party.size", String.valueOf(iIntValue)), TuplesKt.to("search.date", this.analyticsUtils.formatDate$recommender_lib_release(itineraryDate)), TuplesKt.to("search.windowdays", String.valueOf(DateTimeUtilsKt.daysBetweenTodayAnd(this.time, itineraryDate))), TuplesKt.to("s.list1", this.analyticsUtils.generateItinerarySListString$recommender_lib_release(item)), TuplesKt.to("flow.name", "Genie_Itinerary")});
        if (this.destinationCode == DestinationCode.WDW) {
            mapHashMapOf.put("party.makeup", second);
        }
        ItineraryItem itineraryItem = item.getItineraryItem();
        if (itineraryItem == null || (resort = itineraryItem.getResort()) == null || (confirmationNumber = resort.getConfirmationNumber()) == null) {
            uIRecommenderItem = item;
        } else {
            mapHashMapOf.put("confirmation", confirmationNumber);
            uIRecommenderItem = item;
            mapHashMapOf.put("&&products", AnalyticsUtils.updateEventsSection$recommender_lib_release$default(this.analyticsUtils, uIRecommenderItem, "res;" + confirmationNumber + ";1;0.00;[events]", false, true, 4, null));
        }
        Map<String, String> analyticsContext = uIRecommenderItem.getAnalyticsContext();
        if (analyticsContext != null) {
            String orDefault = analyticsContext.getOrDefault("link.type", null);
            if (orDefault != null) {
                mapHashMapOf.put("link.type", orDefault);
            }
            String orDefault2 = analyticsContext.getOrDefault("contentid", null);
            if (orDefault2 != null) {
                mapHashMapOf.put("contentid", orDefault2);
            }
        }
        trackItineraryCardClick(mapHashMapOf);
    }

    public final void trackItineraryCardClick(@NotNull UIRecommenderItem item) {
        String str;
        Intrinsics.checkNotNullParameter(item, "item");
        Map<String, String> analyticsContext = item.getAnalyticsContext();
        if (analyticsContext != null) {
            String strSubstring = analyticsContext.get("&&products");
            String str2 = "";
            if (strSubstring != null) {
                if (!this.analyticsUtils.isGeniePlusFooterEvent$recommender_lib_release(item) && !this.analyticsUtils.isLLFooterEvent$recommender_lib_release(item)) {
                    String strUpdateEventsSection$recommender_lib_release = this.analyticsUtils.updateEventsSection$recommender_lib_release(item, strSubstring, false, true);
                    int length = strUpdateEventsSection$recommender_lib_release.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            i = -1;
                            break;
                        } else if (strUpdateEventsSection$recommender_lib_release.charAt(i) == ',') {
                            break;
                        } else {
                            i++;
                        }
                    }
                    strSubstring = i != -1 ? StringsKt.substring(strSubstring, RangesKt.until(0, i)) : strUpdateEventsSection$recommender_lib_release;
                }
                analyticsContext.put("&&products", strSubstring);
                analyticsContext.put("onesourceid", analyticsContext.getOrDefault("onesourceid", ""));
            }
            String strGenerateItinerarySListString$recommender_lib_release = this.analyticsUtils.generateItinerarySListString$recommender_lib_release(item);
            if (this.analyticsUtils.isGeniePlusFooterEvent$recommender_lib_release(item)) {
                strGenerateItinerarySListString$recommender_lib_release = this.analyticsUtils.getOnlyGeniePlusSList1$recommender_lib_release(strGenerateItinerarySListString$recommender_lib_release);
            } else if (this.analyticsUtils.isLLFooterEvent$recommender_lib_release(item)) {
                strGenerateItinerarySListString$recommender_lib_release = this.analyticsUtils.getOnlyLLsList1$recommender_lib_release(strGenerateItinerarySListString$recommender_lib_release);
            } else {
                int length2 = strGenerateItinerarySListString$recommender_lib_release.length();
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        i2 = -1;
                        break;
                    } else if (strGenerateItinerarySListString$recommender_lib_release.charAt(i2) == ',') {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    strGenerateItinerarySListString$recommender_lib_release = StringsKt.substring(strGenerateItinerarySListString$recommender_lib_release, RangesKt.until(0, i2));
                }
            }
            analyticsContext.put("s.list1", strGenerateItinerarySListString$recommender_lib_release);
            analyticsContext.put("flow.name", "Genie_Itinerary");
            analyticsContext.put("search.time", StringsKt.replace$default(analyticsContext.getOrDefault("search.time", ""), RecommenderConstants.SPACE, "", false, 4, (Object) null));
            analyticsContext.put("discovery.source", "Itinerary");
            List<UIRecommenderItem.StatusInfo> footers = item.getFooters();
            if (footers == null) {
                str = "";
            } else {
                str = "";
                for (UIRecommenderItem.StatusInfo statusInfo : footers) {
                    str2 = ((Object) str2) + statusInfo.getUserAlertAnalyticsType() + RecommenderConstants.COMMA;
                    str = ((Object) str) + statusInfo.getDescription() + RecommenderConstants.COMMA;
                }
            }
            analyticsContext.put("user.alert", StringsKt.removeSuffix(str2, RecommenderConstants.COMMA));
            analyticsContext.put("alert.message", StringsKt.removeSuffix(str, RecommenderConstants.COMMA));
            trackItineraryCardClick(analyticsContext);
        }
    }
}
