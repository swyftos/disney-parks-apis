package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupGeolocation;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.OrderPickupType;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"isFoodPodOrder", "", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "requiresFoodPodGeolocationValidation", "shouldSkipPostBeingPreparedGeofenceRecheck", "effectiveOrderState", "", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OppOrderFoodPodExtKt {
    public static final boolean isFoodPodOrder(@Nullable OppOrder oppOrder) {
        return OrderPickupType.isVending(oppOrder != null ? oppOrder.getPickupType() : null);
    }

    public static final boolean requiresFoodPodGeolocationValidation(@Nullable OppOrder oppOrder) {
        OrderPickupGeolocation orderPickupGeolocationFromOppOrder;
        return isFoodPodOrder(oppOrder) && (orderPickupGeolocationFromOppOrder = OrderPickupGeolocation.INSTANCE.fromOppOrder(oppOrder)) != null && orderPickupGeolocationFromOppOrder.requiresValidation();
    }

    public static final boolean shouldSkipPostBeingPreparedGeofenceRecheck(@Nullable OppOrder oppOrder, int i) {
        return isFoodPodOrder(oppOrder) && i == 2;
    }
}
