package com.disney.wdpro.itinerary_cache.predicates;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.service.business.ItineraryType;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.google.common.base.t;
import java.util.Iterator;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/predicates/LineEntitlementStatusPredicate;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "<init>", "()V", "input", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "apply", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;)Z", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class LineEntitlementStatusPredicate implements t<ItineraryItem> {
    public boolean apply(@Nullable ItineraryItem input) {
        if (input == null || ItineraryType.findType(input.getType()) != ItineraryType.LINE_ENTITLEMENT_ITINERARY_TYPE) {
            return true;
        }
        LineEntitlementItem lineEntitlementItem = (LineEntitlementItem) input;
        if (ItineraryItemStatus.EXPIRED != lineEntitlementItem.getStatus() && ItineraryItemStatus.IN_QUEUE != lineEntitlementItem.getStatus()) {
            if (ItineraryItemStatus.REDEEMED != lineEntitlementItem.getStatus()) {
                return true;
            }
            Iterator it = lineEntitlementItem.getGuests().iterator();
            if (it.hasNext()) {
                Guest guest = (Guest) it.next();
                if (guest.getRedemptionsAllowed() > 0 && guest.getRedemptionsRemaining() > 0) {
                    return true;
                }
            }
        }
        return false;
    }
}
