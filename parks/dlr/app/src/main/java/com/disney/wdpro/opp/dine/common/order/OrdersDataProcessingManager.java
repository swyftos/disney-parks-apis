package com.disney.wdpro.opp.dine.common.order;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public interface OrdersDataProcessingManager {

    public static class OldestActiveOrderUpdateEvent extends t {
    }

    @UIEvent
    void checkAndStoreOldestActiveOrder();

    @UIEvent
    void newOrderAdded(OppOrder oppOrder);

    @UIEvent
    void orderListUpdated();

    @UIEvent
    void orderUpdated(OppOrder oppOrder);
}
