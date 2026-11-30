package com.disney.wdpro.ma.orion.ui.common.analytics.helpers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.purchase.individual.analytics.OrionExpeditedAccessAnalyticsConstants;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u001b\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\f\u0010\tJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001d\u0010!J\u0015\u0010\"\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010!J\u001d\u0010\"\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010#J!\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u0011\u0010$J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010#J)\u0010(\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u00162\b\b\u0002\u0010&\u001a\u00020\u00072\b\b\u0002\u0010'\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J!\u0010,\u001a\u00020\u00072\b\b\u0002\u0010*\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J!\u0010/\u001a\u00020\u00072\b\b\u0002\u0010.\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u0016¢\u0006\u0004\b/\u0010-J!\u00101\u001a\u00020\u00072\b\b\u0002\u00100\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u0016¢\u0006\u0004\b1\u0010-J\u001b\u00105\u001a\u00020\u00072\f\u00104\u001a\b\u0012\u0004\u0012\u00020302¢\u0006\u0004\b5\u00106¨\u00068"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "", "getGeniePurchaseAnalyticsMap", "()Ljava/util/Map;", "getExpeditedAccessAnalyticsMap", "getFlexAnalyticsMap", "getFlexModsAnalyticsMap", "linkCategory", "getAnalyticsMapWithLinkCategory", "(Ljava/lang/String;)Ljava/util/Map;", "flowName", "getAnalyticsMap", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "title", "Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;", ServicesConstants.TYPE, "", "booked", "", "subOrder", "getBannerSLists", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/analytics/slist/MAAnalyticsSList$Companion$Type;ZI)Ljava/lang/String;", "", "trackBackAction", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", ServicesConstants.PRODUCT_TYPE, "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;)V", "trackCloseAction", "(Ljava/lang/String;Ljava/lang/String;)V", "(Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;)Ljava/util/Map;", "isPurchased", "price", "moduleTile", "getGeniePlusBannerSLists", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "premierPassTitle", "isBothBannerPresent", "getPremierBannerSLists", "(Ljava/lang/String;Z)Ljava/lang/String;", "multiPassTitle", "getMultiPassBannerSLists", "notPurchasedTitle", "getNotPurchasedStateSLists", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "getIneligibleReasonGroup", "(Ljava/util/Set;)Ljava/lang/String;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGlobalCtaAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGlobalCtaAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,182:1\n1491#2:183\n1516#2,3:184\n1519#2,3:194\n382#3,7:187\n126#4:197\n153#4,3:198\n*S KotlinDebug\n*F\n+ 1 OrionGlobalCtaAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/common/analytics/helpers/OrionGlobalCtaAnalyticsHelper\n*L\n170#1:183\n170#1:184,3\n170#1:194,3\n170#1:187,7\n172#1:197\n172#1:198,3\n*E\n"})
public final class OrionGlobalCtaAnalyticsHelper extends OrionCommonAnalytics {

    @NotNull
    public static final String EMPTY_SPACE = " ";

    @NotNull
    public static final String EMPTY_STRING = "";
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionAnalyticsProductType.values().length];
            try {
                iArr[OrionAnalyticsProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionAnalyticsProductType.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionAnalyticsProductType.FLEX_MODS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OrionAnalyticsProductType.GENIE_PLUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionGlobalCtaAnalyticsHelper(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
    }

    private final Map<String, String> getAnalyticsMapWithLinkCategory(String linkCategory) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", linkCategory);
        return linkedHashMap;
    }

    private final String getBannerSLists(String title, MAAnalyticsSList.Companion.Type type, boolean booked, int subOrder) {
        MAAnalyticsSList.Builder builderModuleTitle = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(0).suborder(subOrder).section("TipBoard").type(type).moduleTitle(title);
        if (booked) {
            builderModuleTitle.withBookedYes();
        } else {
            builderModuleTitle.withBookedNo();
        }
        return builderModuleTitle.build().toString();
    }

    private final Map<String, String> getExpeditedAccessAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", OrionExpeditedAccessAnalyticsConstants.VALUE_EXPEDITED_ACCESS_LINK_CATEGORY);
        linkedHashMap.put("flow.name", "Genie_Expedited_Access");
        return linkedHashMap;
    }

    private final Map<String, String> getFlexAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "GeniePlusReserve");
        linkedHashMap.put("flow.name", "Genie_Plus_Reservation");
        return linkedHashMap;
    }

    private final Map<String, String> getFlexModsAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "GeniePlusModify");
        linkedHashMap.put("flow.name", "Genie_Plus_Modification");
        return linkedHashMap;
    }

    public static /* synthetic */ String getGeniePlusBannerSLists$default(OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        if ((i & 4) != 0) {
            str2 = "";
        }
        return orionGlobalCtaAnalyticsHelper.getGeniePlusBannerSLists(z, str, str2);
    }

    private final Map<String, String> getGeniePurchaseAnalyticsMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", "GeniePlusPurchase");
        linkedHashMap.put("flow.name", "Genie_Plus_Purchase");
        return linkedHashMap;
    }

    public static /* synthetic */ String getMultiPassBannerSLists$default(OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return orionGlobalCtaAnalyticsHelper.getMultiPassBannerSLists(str, z);
    }

    public static /* synthetic */ String getNotPurchasedStateSLists$default(OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return orionGlobalCtaAnalyticsHelper.getNotPurchasedStateSLists(str, z);
    }

    public static /* synthetic */ String getPremierBannerSLists$default(OrionGlobalCtaAnalyticsHelper orionGlobalCtaAnalyticsHelper, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return orionGlobalCtaAnalyticsHelper.getPremierBannerSLists(str, z);
    }

    @NotNull
    public final Map<String, String> getAnalyticsMap(@NotNull OrionAnalyticsProductType productType) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return getExpeditedAccessAnalyticsMap();
        }
        if (i == 2) {
            return getFlexAnalyticsMap();
        }
        if (i != 3) {
            return i != 4 ? new LinkedHashMap() : getGeniePurchaseAnalyticsMap();
        }
        return getFlexModsAnalyticsMap();
    }

    @NotNull
    public final String getGeniePlusBannerSLists(boolean isPurchased, @NotNull String price, @NotNull String moduleTile) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(moduleTile, "moduleTile");
        MAAnalyticsSList.Builder builderSection = new MAAnalyticsSList.Builder((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 524287, (DefaultConstructorMarker) null).order(0).suborder(1).section("TipBoard");
        if (price.length() > 0) {
            builderSection.pricePer(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(price));
            builderSection.displayPrice(OrionCommonAnalyticsKt.toAnalyticsPriceFormat(price));
        }
        if (isPurchased) {
            builderSection.type(MAAnalyticsSList.Companion.Type.LL);
            builderSection.withBookedYes();
            builderSection.moduleTitle(moduleTile);
            builderSection.timeWindow("0");
        } else {
            builderSection.type(MAAnalyticsSList.Companion.Type.OFFER);
            builderSection.moduleTitle(OrionCommonAnalyticsConstants.VALUE_DISNEY_GENIEPLUSS);
            builderSection.withBookedNo();
        }
        return builderSection.build().toString();
    }

    @NotNull
    public final String getIneligibleReasonGroup(@NotNull Set<OrionGuestModel> ineligibleGuests) {
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : ineligibleGuests) {
            OrionGuestModel.PartyIneligibleReasonInfo ineligibleReason = ((OrionGuestModel) obj).getIneligibleReason();
            String reason = ineligibleReason != null ? ineligibleReason.getReason() : null;
            Object arrayList = linkedHashMap.get(reason);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(reason, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList2.add(entry.getKey() + ":" + ((Collection) entry.getValue()).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    @NotNull
    public final String getMultiPassBannerSLists(@NotNull String multiPassTitle, boolean isBothBannerPresent) {
        Intrinsics.checkNotNullParameter(multiPassTitle, "multiPassTitle");
        return getBannerSLists(multiPassTitle, MAAnalyticsSList.Companion.Type.LL, true, isBothBannerPresent ? 2 : 1);
    }

    @NotNull
    public final String getNotPurchasedStateSLists(@NotNull String notPurchasedTitle, boolean isBothBannerPresent) {
        Intrinsics.checkNotNullParameter(notPurchasedTitle, "notPurchasedTitle");
        return getBannerSLists(notPurchasedTitle, MAAnalyticsSList.Companion.Type.OFFER, false, isBothBannerPresent ? 2 : 1);
    }

    @NotNull
    public final String getPremierBannerSLists(@NotNull String premierPassTitle, boolean isBothBannerPresent) {
        Intrinsics.checkNotNullParameter(premierPassTitle, "premierPassTitle");
        return getBannerSLists(premierPassTitle, MAAnalyticsSList.Companion.Type.PPA, true, isBothBannerPresent ? 2 : 1);
    }

    public final void trackBackAction(@NotNull String linkCategory) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        trackAction(OrionCommonAnalyticsConstants.ACTION_BACK, getAnalyticsMapWithLinkCategory(linkCategory));
    }

    public final void trackCloseAction(@NotNull OrionAnalyticsProductType productType) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        trackAction(OrionCommonAnalyticsConstants.ACTION_CLOSE, getAnalyticsMap(productType));
    }

    public final void trackBackAction(@NotNull OrionAnalyticsProductType productType) {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        trackAction(OrionCommonAnalyticsConstants.ACTION_BACK, getAnalyticsMap(productType));
    }

    public final void trackCloseAction(@NotNull String linkCategory, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        trackAction(OrionCommonAnalyticsConstants.ACTION_CLOSE, getAnalyticsMap(linkCategory, flowName));
    }

    public final void trackBackAction(@NotNull String linkCategory, @NotNull String flowName) {
        Intrinsics.checkNotNullParameter(linkCategory, "linkCategory");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        trackAction(OrionCommonAnalyticsConstants.ACTION_BACK, getAnalyticsMap(linkCategory, flowName));
    }

    private final Map<String, String> getAnalyticsMap(String linkCategory, String flowName) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category", linkCategory);
        linkedHashMap.put("flow.name", flowName);
        return linkedHashMap;
    }
}
