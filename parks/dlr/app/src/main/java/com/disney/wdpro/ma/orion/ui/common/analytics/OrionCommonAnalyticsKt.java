package com.disney.wdpro.ma.orion.ui.common.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModelKt;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00060\u0005\u001a\u0014\u0010\u0007\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001j\u0002`\b0\u0005\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\r*\u00020\u000bH\u0000\u001a\n\u0010\u000e\u001a\u00020\u0003*\u00020\u000f*\n\u0010\u0000\"\u00020\u00012\u00020\u0001¨\u0006\u0010"}, d2 = {"OrionGuestModelDomain", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "toAnalyticsPriceFormat", "", "getIneligibleReasonGroup", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "getIneligibleReasonGroupDomain", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionGuestModelDomain;", "isAvailable", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "getViewType", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/AnalyticsViewType;", "getEVar36", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionCommonAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionCommonAnalytics.kt\ncom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalyticsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,118:1\n1491#2:119\n1516#2,3:120\n1519#2,3:130\n1491#2:137\n1516#2,3:138\n1519#2,3:148\n382#3,7:123\n382#3,7:141\n126#4:133\n153#4,3:134\n126#4:151\n153#4,3:152\n*S KotlinDebug\n*F\n+ 1 OrionCommonAnalytics.kt\ncom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalyticsKt\n*L\n33#1:119\n33#1:120,3\n33#1:130,3\n41#1:137\n41#1:138,3\n41#1:148,3\n33#1:123,7\n41#1:141,7\n35#1:133\n35#1:134,3\n43#1:151\n43#1:152,3\n*E\n"})
public final class OrionCommonAnalyticsKt {
    @NotNull
    public static final String getEVar36(@NotNull OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "<this>");
        return "eVar36=" + (orionFacilityInfo.isPreferred() ? "custom" : OrionDeepLinkConstants.PAM_DEFAULT) + ":" + orionFacilityInfo.getType();
    }

    @NotNull
    public static final String getIneligibleReasonGroup(@NotNull Collection<OrionGuestModel> collection) {
        String reason;
        Intrinsics.checkNotNullParameter(collection, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collection) {
            OrionGuestModel.PartyIneligibleReasonInfo ineligibleReason = ((OrionGuestModel) obj).getIneligibleReason();
            if (ineligibleReason == null || (reason = ineligibleReason.getReason()) == null) {
                reason = "";
            }
            Object arrayList = linkedHashMap.get(reason);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(reason, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList(sortedMap.size());
        for (Map.Entry entry : sortedMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            arrayList2.add(key + ":" + ((Collection) value).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    @NotNull
    public static final String getIneligibleReasonGroupDomain(@NotNull Collection<com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : collection) {
            String type = OrionGuestModelKt.getConflictType(((com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuestModel) obj).getEligibilityState()).getType();
            Object arrayList = linkedHashMap.get(type);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(type, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        SortedMap sortedMap = MapsKt.toSortedMap(linkedHashMap);
        ArrayList arrayList2 = new ArrayList(sortedMap.size());
        for (Map.Entry entry : sortedMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            arrayList2.add(key + ":" + ((Collection) value).size());
        }
        return ListExtensionsKt.joinWithCommas(arrayList2);
    }

    @NotNull
    public static final AnalyticsViewType getViewType(@NotNull OrionDiningExperience orionDiningExperience) {
        Intrinsics.checkNotNullParameter(orionDiningExperience, "<this>");
        OrionDiningReservation dine = orionDiningExperience.getDine();
        if (dine != null && dine.getPreExistingPlan()) {
            return AnalyticsViewType.RESERVATION;
        }
        OrionDiningMobileOrder mobileOrder = orionDiningExperience.getMobileOrder();
        if (mobileOrder != null && mobileOrder.getPreExistingPlan()) {
            return AnalyticsViewType.MOBILE_ORDER;
        }
        OrionDiningWalkUp walkUp = orionDiningExperience.getWalkUp();
        if (walkUp == null || !walkUp.getPreExistingPlan()) {
            return isAvailable(orionDiningExperience) ? AnalyticsViewType.AVAILABLE : AnalyticsViewType.UNAVAILABLE;
        }
        return AnalyticsViewType.DINING_WALK_UP;
    }

    public static final boolean isAvailable(@NotNull OrionDiningExperience orionDiningExperience) {
        Intrinsics.checkNotNullParameter(orionDiningExperience, "<this>");
        OrionDiningReservation dine = orionDiningExperience.getDine();
        if (dine != null ? dine.getAvailable() : false) {
            return true;
        }
        OrionDiningMobileOrder mobileOrder = orionDiningExperience.getMobileOrder();
        if (mobileOrder != null ? mobileOrder.getAvailable() : false) {
            return true;
        }
        OrionDiningWalkUp walkUp = orionDiningExperience.getWalkUp();
        return walkUp != null ? walkUp.getAvailable() : false;
    }

    @NotNull
    public static final String toAnalyticsPriceFormat(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.isBlank(str)) {
            return "0.00";
        }
        try {
            String str2 = String.format(Locale.US, "%.02f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(StringsKt.replace$default(StringsKt.removePrefix(str, "$"), ",", "", false, 4, (Object) null)))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        } catch (Exception unused) {
            return "0.00";
        }
    }
}
