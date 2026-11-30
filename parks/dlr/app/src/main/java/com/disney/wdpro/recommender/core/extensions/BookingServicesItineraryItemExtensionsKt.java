package com.disney.wdpro.recommender.core.extensions;

import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006\u0007"}, d2 = {"onEachLogNullFlexEntitlementIds", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "logAction", "Lkotlin/Function1;", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementItem;", "", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingServicesItineraryItemExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingServicesItineraryItemExtensions.kt\ncom/disney/wdpro/recommender/core/extensions/BookingServicesItineraryItemExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n2756#2:18\n1#3:19\n*S KotlinDebug\n*F\n+ 1 BookingServicesItineraryItemExtensions.kt\ncom/disney/wdpro/recommender/core/extensions/BookingServicesItineraryItemExtensionsKt\n*L\n9#1:18\n9#1:19\n*E\n"})
public final class BookingServicesItineraryItemExtensionsKt {
    @NotNull
    public static final List<ItineraryItem> onEachLogNullFlexEntitlementIds(@NotNull List<? extends ItineraryItem> list, @NotNull Function1<? super LineEntitlementItem, Unit> function1) {
        String facilityId;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "logAction");
        List<? extends ItineraryItem> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            LineEntitlementItem lineEntitlementItem = (ItineraryItem) it.next();
            if (lineEntitlementItem instanceof LineEntitlementItem) {
                LineEntitlementItem lineEntitlementItem2 = lineEntitlementItem;
                if (lineEntitlementItem2.getKind() == LineEntitlementKind.FLEX && ((facilityId = lineEntitlementItem2.getFacilityId()) == null || facilityId.length() == 0)) {
                    function1.invoke(lineEntitlementItem);
                }
            }
        }
        return list2;
    }
}
