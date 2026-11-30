package com.disney.wdpro.myplanrevamp.tracking;

import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Singleton
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u001a\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\tJ\u001f\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0015J1\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0012¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tJ4\u0010\u001c\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fJ\u000e\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\tJ\u0016\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u0014J'\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\t2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020\u0014¢\u0006\u0002\u0010*J:\u0010+\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\u0006\u0010-\u001a\u00020\u0012J\u0010\u0010.\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010\tJ\"\u00100\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\tJ\u0006\u00101\u001a\u00020\u0007JM\u00102\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0018\u001a\u00020\u0012¢\u0006\u0002\u00105JC\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\t2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u00109J`\u0010:\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?2\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fJf\u0010@\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?J\u000e\u0010A\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tJ\u0016\u0010B\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tJ\u0014\u0010C\u001a\u0004\u0018\u00010\t2\b\u0010>\u001a\u0004\u0018\u00010?H\u0002J\u0019\u0010D\u001a\u0004\u0018\u00010\t2\b\u0010E\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010H\u001a\u00020\u00072\u0006\u0010I\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010J\u001a\u00020\u0007J>\u0010K\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010L\u001a\u00020\t2\b\u00108\u001a\u0004\u0018\u00010\t2\b\u0010,\u001a\u0004\u0018\u00010\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\t2\b\u0010M\u001a\u0004\u0018\u00010\tJ\u0016\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006P"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "trackingCalenderPageNextButtonClickEvent", "", "pageName", "", "planDate", "popupName", "trackingCalenderPageSwitchNewDateButtonClickEvent", "ctaName", "trackingEntryPassPageEvent", "eventName", "trackingMyPlanLandingPageViewEvent", "isEmpty", "", "planWindow", "", "(ZLjava/lang/Integer;)V", "trackingMyPlanLandingCTAClickEvent", "ctaClickName", "alwaysShowPlanWindow", "(Ljava/lang/String;ZLjava/lang/Integer;Z)V", "trackingUpsellViewEvent", "produceName", "trackingAddWishItemClickEvent", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_ENTITY_TYPE, "facilityIds", "", "trackingSearchClickEvent", "searchKeyword", "trackingSearchKeywordClickEvent", "keyword", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "trackSearchResultEvent", "searchContent", "searchRequestTime", "", "searchResultSize", "(Ljava/lang/String;Ljava/lang/Float;I)V", "trackSearchResultCheckEvent", "facilityId", "isAdded", "trackingTemplateDetailPageViewEvent", "templateName", "trackingTemplateClickEvent", "trackingMyPlanMapListPageViewEvent", "trackingPlanListItemClickEvent", "isEmptyPlanList", "itemType", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Z)V", "trackingBannerViewEvent", "bannerName", "productName", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "trackingMyPlanDetailPageViewEvent", "entryPoint", "productType", "productCategory", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "trackingMyPlanDetailClickEvent", "trackingMyPlanPopupViewEvent", "trackingPopupClickEvent", "buildPaid", "buildItemStatus", "isEmptyPlan", "(Ljava/lang/Boolean;)Ljava/lang/String;", "trackingCTAClickEvent", "trackingPageViewEvent", "pageEventName", "trackingCancelDSPPageViewEvent", "trackingCancelDSPEvent", "groupSize", "timeSlot", "trackingCancelDSPSuccessPopupClickEvent", "popupText", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MyPlanTrackingHelper {
    private final AnalyticsHelper analyticsHelper;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.PAID_EPEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.COMP_EPEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.ANNUAL_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EntitlementType.MH1_EPA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EntitlementType.MH2_EPA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EntitlementType.MH3_EPA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MyPlanTrackingHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
    }

    private final String buildItemStatus(Boolean isEmptyPlan) {
        if (isEmptyPlan == null) {
            return null;
        }
        return isEmptyPlan.booleanValue() ? MyPlanTrackingConstants.VALUE_EMPTY : MyPlanTrackingConstants.VALUE_NOT_EMPTY;
    }

    private final String buildPaid(EntitlementType entitlementType) {
        switch (entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()]) {
            case 1:
            case 2:
                return "paid_epep";
            case 3:
                return "diamond_ap_benefit";
            case 4:
            case 5:
            case 6:
                return "hotel_benefit";
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackingAddWishItemClickEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, String str2, String str3, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingAddWishItemClickEvent");
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            list = null;
        }
        myPlanTrackingHelper.trackingAddWishItemClickEvent(str, str2, str3, list);
    }

    public static /* synthetic */ void trackingBannerViewEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, Boolean bool, Integer num, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingBannerViewEvent");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        myPlanTrackingHelper.trackingBannerViewEvent(str, bool, num, str2, str3);
    }

    public static /* synthetic */ void trackingEntryPassPageEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingEntryPassPageEvent");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        myPlanTrackingHelper.trackingEntryPassPageEvent(str, str2);
    }

    public static /* synthetic */ void trackingMyPlanDetailClickEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, String str2, String str3, String str4, String str5, String str6, String str7, EntitlementType entitlementType, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingMyPlanDetailClickEvent");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        if ((i & 128) != 0) {
            entitlementType = null;
        }
        myPlanTrackingHelper.trackingMyPlanDetailClickEvent(str, str2, str3, str4, str5, str6, str7, entitlementType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackingMyPlanDetailPageViewEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, String str2, String str3, String str4, String str5, EntitlementType entitlementType, List list, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingMyPlanDetailPageViewEvent");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            entitlementType = null;
        }
        if ((i & 64) != 0) {
            list = null;
        }
        myPlanTrackingHelper.trackingMyPlanDetailPageViewEvent(str, str2, str3, str4, str5, entitlementType, list);
    }

    public static /* synthetic */ void trackingMyPlanLandingCTAClickEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, boolean z, Integer num, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingMyPlanLandingCTAClickEvent");
        }
        if ((i & 4) != 0) {
            num = 0;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        myPlanTrackingHelper.trackingMyPlanLandingCTAClickEvent(str, z, num, z2);
    }

    public static /* synthetic */ void trackingMyPlanLandingPageViewEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, boolean z, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingMyPlanLandingPageViewEvent");
        }
        if ((i & 2) != 0) {
            num = 0;
        }
        myPlanTrackingHelper.trackingMyPlanLandingPageViewEvent(z, num);
    }

    public static /* synthetic */ void trackingPlanListItemClickEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, Boolean bool, Integer num, String str2, String str3, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingPlanListItemClickEvent");
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        myPlanTrackingHelper.trackingPlanListItemClickEvent(str, bool, num, str2, str3, z);
    }

    public static /* synthetic */ void trackingTemplateClickEvent$default(MyPlanTrackingHelper myPlanTrackingHelper, String str, String str2, String str3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackingTemplateClickEvent");
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        myPlanTrackingHelper.trackingTemplateClickEvent(str, str2, str3);
    }

    public final void trackSearchResultCheckEvent(String searchContent, int position, int searchResultSize, String facilityId, String entityType, boolean isAdded) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.analyticsHelper.trackEvent("search_result_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.MYPLAN_SEARCH_PAGE_NAME), Maps.immutableEntry("search_keyword", searchContent), Maps.immutableEntry("search_results_order", (position + 1) + "/" + searchResultSize), Maps.immutableEntry("search_results_number", String.valueOf(searchResultSize)), Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(facilityId)), Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(entityType)), Maps.immutableEntry("cta_name", isAdded ? MyPlanTrackingConstants.ADD_CAT_NAME : "cancel"));
    }

    public final void trackSearchResultEvent(String searchContent, Float searchRequestTime, int searchResultSize) {
        this.analyticsHelper.trackEvent("search_result", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.MYPLAN_SEARCH_PAGE_NAME), Maps.immutableEntry("search_results_number", String.valueOf(searchResultSize)), Maps.immutableEntry("search_results_time", String.valueOf(searchRequestTime)), Maps.immutableEntry("search_keyword", searchContent));
    }

    public final void trackingAddWishItemClickEvent(String pageName, String ctaClickName, String entityType, List<String> facilityIds) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(ctaClickName, "ctaClickName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName));
        linkedHashMap.put("cta_name", ctaClickName);
        if (entityType != null) {
            linkedHashMap.put("entity_type", entityType);
        }
        List<String> list = facilityIds;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = facilityIds;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(FacilityAnalyticsHelperUtilsKt.splitFacilityId((String) it.next()));
            }
            linkedHashMap.put("facility_id", CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        }
        this.analyticsHelper.trackEvent("cta_click", linkedHashMap);
    }

    public final void trackingBannerViewEvent(String bannerName, Boolean isEmptyPlanList, Integer planWindow, String facilityId, String productName) {
        Intrinsics.checkNotNullParameter(bannerName, "bannerName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE));
        linkedHashMap.put(MyPlanTrackingConstants.KEY_BANNER_NAME, bannerName);
        String strBuildItemStatus = buildItemStatus(isEmptyPlanList);
        if (strBuildItemStatus != null) {
            linkedHashMap.put(MyPlanTrackingConstants.KEY_ITEM_STATUS, strBuildItemStatus);
        }
        if (isEmptyPlanList != null && planWindow != null) {
            linkedHashMap.put(MyPlanTrackingConstants.KEY_PLAN_WINDOW, isEmptyPlanList.booleanValue() ? MyPlanTrackingConstants.VALUE_NULL : planWindow.toString());
        }
        if (facilityId != null) {
            linkedHashMap.put("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(facilityId));
        }
        if (productName != null) {
            linkedHashMap.put("product_name", productName);
        }
        this.analyticsHelper.trackEvent(MyPlanTrackingConstants.KEY_EVENT_BANNER_VIEW, linkedHashMap);
    }

    public final void trackingCTAClickEvent(String ctaName, String pageName) {
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.analyticsHelper.trackEvent("cta_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName)), Maps.immutableEntry("cta_name", ctaName));
    }

    public final void trackingCalenderPageNextButtonClickEvent(String pageName, String planDate, String popupName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        this.analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", pageName), Maps.immutableEntry("popup_name", popupName), Maps.immutableEntry("cta_name", MyPlanTrackingConstants.VALUE_NEXT), Maps.immutableEntry("plan_date", planDate));
    }

    public final void trackingCalenderPageSwitchNewDateButtonClickEvent(String ctaName, String planDate) {
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        Intrinsics.checkNotNullParameter(planDate, "planDate");
        this.analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry("popup_name", MyPlanTrackingConstants.VALUE_SWITCH_NEW_DATE), Maps.immutableEntry("cta_name", ctaName), Maps.immutableEntry(MyPlanTrackingConstants.KEY_NEW_SELECTED_DATE, planDate));
    }

    public final void trackingCancelDSPEvent(String eventName, String groupSize, String productName, String facilityId, String entityType, String timeSlot) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(groupSize, "groupSize");
        this.analyticsHelper.trackEvent(eventName, Maps.immutableEntry("screen_type", "standby_pass"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.VALUE_STANDBY_PASS_CANCEL), Maps.immutableEntry("party_number", groupSize), Maps.immutableEntry("product_name", productName), Maps.immutableEntry("facility_id", facilityId), Maps.immutableEntry("entity_type", entityType), Maps.immutableEntry("time_slot", timeSlot));
    }

    public final void trackingCancelDSPPageViewEvent() {
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", "standby_pass"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.VALUE_STANDBY_PASS_CANCEL));
    }

    public final void trackingCancelDSPSuccessPopupClickEvent(String popupText, String ctaName) {
        Intrinsics.checkNotNullParameter(popupText, "popupText");
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        this.analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "standby_pass"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.VALUE_STANDBY_PASS_CANCEL), Maps.immutableEntry("popup_name", MyPlanTrackingConstants.EVENT_DSP_CANCEL_SUCCESS), Maps.immutableEntry("popup_text", popupText), Maps.immutableEntry("cta_name", ctaName));
    }

    public final void trackingEntryPassPageEvent(String eventName, String ctaName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.analyticsHelper.trackEvent(eventName, Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry("popup_name", "park_admission"), Maps.immutableEntry("cta_name", ctaName));
    }

    public final void trackingMyPlanDetailClickEvent(String pageName, String ctaClickName, String entryPoint, String itemType, String facilityId, String productType, String productCategory, EntitlementType entitlementType) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        if (pageName != null) {
            linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName));
        }
        if (ctaClickName != null) {
            linkedHashMap.put("cta_name", ctaClickName);
        }
        if (entryPoint != null) {
            linkedHashMap.put("entry_point", entryPoint);
        }
        if (itemType != null) {
            String lowerCase = itemType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_ITEM_TYPE, lowerCase);
        }
        if (facilityId != null) {
            linkedHashMap.put("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(facilityId));
        }
        if (productType != null) {
            linkedHashMap.put("product_type", productType);
        }
        if (productCategory != null) {
            String lowerCase2 = productCategory.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            linkedHashMap.put("product_category", lowerCase2);
        }
        String strBuildPaid = buildPaid(entitlementType);
        if (strBuildPaid != null) {
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_IF_PAID_KEY, strBuildPaid);
        }
        this.analyticsHelper.trackEvent("cta_click", linkedHashMap);
    }

    public final void trackingMyPlanDetailPageViewEvent(String pageName, String entryPoint, String itemType, String productType, String productCategory, EntitlementType entitlementType, List<String> facilityIds) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        if (pageName != null) {
            linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName));
        }
        if (entryPoint != null) {
            linkedHashMap.put("entry_point", entryPoint);
        }
        if (itemType != null) {
            String lowerCase = itemType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_ITEM_TYPE, lowerCase);
        }
        if (productType != null) {
            linkedHashMap.put("product_type", productType);
        }
        if (productCategory != null) {
            String lowerCase2 = productCategory.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            linkedHashMap.put("product_category", lowerCase2);
        }
        String strBuildPaid = buildPaid(entitlementType);
        if (strBuildPaid != null) {
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_IF_PAID_KEY, strBuildPaid);
        }
        List<String> list = facilityIds;
        if (list != null && !list.isEmpty()) {
            List<String> list2 = facilityIds;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(FacilityAnalyticsHelperUtilsKt.splitFacilityId((String) it.next()));
            }
            linkedHashMap.put("facility_id", CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null));
        }
        this.analyticsHelper.trackEvent("page_view", linkedHashMap);
    }

    public final void trackingMyPlanLandingCTAClickEvent(String ctaClickName, boolean isEmpty, Integer planWindow, boolean alwaysShowPlanWindow) {
        Intrinsics.checkNotNullParameter(ctaClickName, "ctaClickName");
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", "myplan");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE));
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry("cta_name", ctaClickName);
        Map.Entry entryImmutableEntry4 = Maps.immutableEntry(MyPlanTrackingConstants.KEY_ITEM_STATUS, isEmpty ? MyPlanTrackingConstants.VALUE_EMPTY : MyPlanTrackingConstants.VALUE_NOT_EMPTY);
        String strValueOf = (!alwaysShowPlanWindow && isEmpty) ? MyPlanTrackingConstants.VALUE_NULL : String.valueOf(planWindow);
        analyticsHelper.trackEvent("cta_click", entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, entryImmutableEntry4, Maps.immutableEntry(MyPlanTrackingConstants.KEY_PLAN_WINDOW, strValueOf));
    }

    public final void trackingMyPlanLandingPageViewEvent(boolean isEmpty, Integer planWindow) {
        this.analyticsHelper.trackEvent("page_view", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry(MyPlanTrackingConstants.KEY_ITEM_STATUS, isEmpty ? MyPlanTrackingConstants.VALUE_EMPTY : MyPlanTrackingConstants.VALUE_NOT_EMPTY), Maps.immutableEntry(MyPlanTrackingConstants.KEY_PLAN_WINDOW, isEmpty ? MyPlanTrackingConstants.VALUE_NULL : String.valueOf(planWindow)));
    }

    public final void trackingMyPlanMapListPageViewEvent() {
        this.analyticsHelper.trackEvent("map_view", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName("map")));
    }

    public final void trackingMyPlanPopupViewEvent(String popupName) {
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        this.analyticsHelper.trackEvent("popup_view", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry("popup_name", popupName));
    }

    public final void trackingPageViewEvent(String pageEventName, String pageName) {
        Intrinsics.checkNotNullParameter(pageEventName, "pageEventName");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.analyticsHelper.trackEvent(pageEventName, Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName)));
    }

    public final void trackingPlanListItemClickEvent(String ctaName, Boolean isEmptyPlanList, Integer planWindow, String itemType, String facilityId, boolean alwaysShowPlanWindow) {
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE));
        linkedHashMap.put("cta_name", ctaName);
        String strBuildItemStatus = buildItemStatus(isEmptyPlanList);
        if (strBuildItemStatus != null) {
            linkedHashMap.put(MyPlanTrackingConstants.KEY_ITEM_STATUS, strBuildItemStatus);
        }
        if (isEmptyPlanList != null && planWindow != null) {
            String string = (!alwaysShowPlanWindow && isEmptyPlanList.booleanValue()) ? MyPlanTrackingConstants.VALUE_NULL : planWindow.toString();
            linkedHashMap.put(MyPlanTrackingConstants.KEY_PLAN_WINDOW, string);
        }
        if (itemType != null) {
            String lowerCase = itemType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_ITEM_TYPE, lowerCase);
        }
        if (facilityId != null && facilityId.length() != 0) {
            linkedHashMap.put("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(facilityId));
        }
        this.analyticsHelper.trackEvent("cta_click", linkedHashMap);
    }

    public final void trackingPopupClickEvent(String ctaName, String popupName) {
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        Intrinsics.checkNotNullParameter(popupName, "popupName");
        this.analyticsHelper.trackEvent("popup_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry("popup_name", popupName), Maps.immutableEntry("cta_name", ctaName));
    }

    public final void trackingSearchClickEvent(String searchKeyword) {
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        this.analyticsHelper.trackEvent("search_apply_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.MYPLAN_SEARCH_INPUT_PAGE_NAME), Maps.immutableEntry("cta_name", "search"), Maps.immutableEntry("search_keyword", searchKeyword));
    }

    public final void trackingSearchKeywordClickEvent(String keyword, int position) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.analyticsHelper.trackEvent("hot_keyword_click", Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.MYPLAN_SEARCH_INPUT_PAGE_NAME), Maps.immutableEntry("search_keyword", keyword), Maps.immutableEntry("search_keyword_ranking", String.valueOf(position + 1)));
    }

    public final void trackingTemplateClickEvent(String pageName, String ctaClickName, String templateName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(ctaClickName, "ctaClickName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("screen_type", "myplan");
        linkedHashMap.put("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(pageName));
        linkedHashMap.put("cta_name", ctaClickName);
        if (templateName != null) {
            linkedHashMap.put(MyPlanTrackingConstants.MYPLAN_TEMPLATE_NAME_KEY, templateName);
        }
        this.analyticsHelper.trackEvent("cta_click", linkedHashMap);
    }

    public final void trackingTemplateDetailPageViewEvent(String templateName) {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("screen_type", "myplan");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName("template_detail"));
        if (templateName == null) {
            templateName = "";
        }
        analyticsHelper.trackEvent("page_view", entryImmutableEntry, entryImmutableEntry2, Maps.immutableEntry(MyPlanTrackingConstants.MYPLAN_TEMPLATE_NAME_KEY, templateName));
    }

    public final void trackingUpsellViewEvent(String eventName, String produceName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(produceName, "produceName");
        this.analyticsHelper.trackEvent(eventName, Maps.immutableEntry("screen_type", "myplan"), Maps.immutableEntry("page_name", MyPlanTrackingConstants.INSTANCE.buildMyPlanPageName(MyPlanTrackingConstants.PAGE_NAME_HOMEPAGE)), Maps.immutableEntry(MyPlanTrackingConstants.KEY_BANNER_NAME, MyPlanTrackingConstants.VALUE_UPSELL), Maps.immutableEntry("product_name", produceName));
    }
}
