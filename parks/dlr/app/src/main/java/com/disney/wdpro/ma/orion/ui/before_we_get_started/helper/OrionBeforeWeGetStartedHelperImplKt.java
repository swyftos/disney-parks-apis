package com.disney.wdpro.ma.orion.ui.before_we_get_started.helper;

import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.JamModifiableGuests;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.itinerary.cache.MAEntitlementGuestDetails;
import com.disney.wdpro.ma.support.itinerary.cache.MAItinerary;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0018\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000\u001a \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"plansToPlansByOrderId", "", "Lcom/disney/wdpro/ma/support/itinerary/cache/MAItinerary$MAEntitlementPlan$MALineEntitlementPlan;", "planToOrderDetailsMapper", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "facilityId", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionBeforeWeGetStartedHelperImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionBeforeWeGetStartedHelperImpl.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImplKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1374#2:179\n1460#2,2:180\n1491#2:182\n1516#2,3:183\n1519#2,3:193\n1761#2,3:206\n1462#2,3:212\n1563#2:215\n1634#2,2:216\n295#2,2:218\n774#2:220\n865#2,2:221\n1563#2:223\n1634#2,3:224\n774#2:227\n865#2,2:228\n1563#2:230\n1634#2,3:231\n1636#2:234\n382#3,7:186\n136#4,9:196\n216#4:205\n217#4:210\n145#4:211\n1#5:209\n*S KotlinDebug\n*F\n+ 1 OrionBeforeWeGetStartedHelperImpl.kt\ncom/disney/wdpro/ma/orion/ui/before_we_get_started/helper/OrionBeforeWeGetStartedHelperImplKt\n*L\n135#1:179\n135#1:180,2\n138#1:182\n138#1:183,3\n138#1:193,3\n142#1:206,3\n135#1:212,3\n154#1:215\n154#1:216,2\n155#1:218,2\n159#1:220\n159#1:221,2\n159#1:223\n159#1:224,3\n163#1:227\n163#1:228,2\n164#1:230\n164#1:231,3\n154#1:234\n138#1:186,7\n141#1:196,9\n141#1:205\n141#1:210\n141#1:211\n141#1:209\n*E\n"})
public final class OrionBeforeWeGetStartedHelperImplKt {
    @NotNull
    public static final List<OrderDetails> planToOrderDetailsMapper(@NotNull List<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan> list, @NotNull String str) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        List<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan> list2 = list;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan = (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan) it.next();
            Iterator it2 = mALineEntitlementPlan.getGuests().iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((MAEntitlementGuestDetails) next).getCanModify());
            MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) next;
            String orderId = mAEntitlementGuestDetails != null ? mAEntitlementGuestDetails.getOrderId() : null;
            String itemId = mAEntitlementGuestDetails != null ? mAEntitlementGuestDetails.getItemId() : null;
            List guests = mALineEntitlementPlan.getGuests();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : guests) {
                if (((MAEntitlementGuestDetails) obj).getCanModify()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, i));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((MAEntitlementGuestDetails) it3.next()).getGuestId());
            }
            ModifyState modifyState = ModifyState.SINGLE_PASS;
            List guests2 = mALineEntitlementPlan.getGuests();
            ArrayList<MAEntitlementGuestDetails> arrayList4 = new ArrayList();
            for (Object obj2 : guests2) {
                if (((MAEntitlementGuestDetails) obj2).getCanModify()) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, i));
            for (MAEntitlementGuestDetails mAEntitlementGuestDetails2 : arrayList4) {
                arrayList5.add(new JamModifiableGuests(mAEntitlementGuestDetails2.getFirstName(), mAEntitlementGuestDetails2.getLastName(), mAEntitlementGuestDetails2.getFirstName() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + mAEntitlementGuestDetails2.getLastName(), new MAAssetType.MAImageAsset(mAEntitlementGuestDetails2.getAvatarImage(), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null)));
                it = it;
            }
            arrayList.add(new OrderDetails(orderId, itemId, arrayList3, modifyState, arrayList5, str2));
            str2 = str;
            it = it;
            i = 10;
        }
        return arrayList;
    }

    @NotNull
    public static final List<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan> plansToPlansByOrderId(@NotNull List<MAItinerary.MAEntitlementPlan.MALineEntitlementPlan> list) {
        MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlanCopy$default;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (MAItinerary.MAEntitlementPlan.MALineEntitlementPlan mALineEntitlementPlan : list) {
            List guests = mALineEntitlementPlan.getGuests();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : guests) {
                MAEntitlementGuestDetails mAEntitlementGuestDetails = (MAEntitlementGuestDetails) obj;
                Pair pair = new Pair(mAEntitlementGuestDetails.getOrderId(), mAEntitlementGuestDetails.getItemId());
                Object arrayList2 = linkedHashMap.get(pair);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap.put(pair, arrayList2);
                }
                ((List) arrayList2).add(obj);
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                List list2 = (List) ((Map.Entry) it.next()).getValue();
                List list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it2 = list3.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            mALineEntitlementPlanCopy$default = null;
                            break;
                        }
                        if (((MAEntitlementGuestDetails) it2.next()).getCanModify()) {
                            mALineEntitlementPlanCopy$default = MAItinerary.MAEntitlementPlan.MALineEntitlementPlan.copy$default(mALineEntitlementPlan, (String) null, (String) null, (MAItinerary.MAEntitlementPlan.PlanType) null, list2, (LocalDateTime) null, (LocalDateTime) null, false, false, 247, (Object) null);
                            break;
                        }
                    }
                } else {
                    mALineEntitlementPlanCopy$default = null;
                    break;
                }
                if (mALineEntitlementPlanCopy$default != null) {
                    arrayList3.add(mALineEntitlementPlanCopy$default);
                }
            }
            CollectionsKt.addAll(arrayList, arrayList3);
        }
        return arrayList;
    }
}
