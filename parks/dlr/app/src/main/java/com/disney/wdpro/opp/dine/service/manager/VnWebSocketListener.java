package com.disney.wdpro.opp.dine.service.manager;

import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public interface VnWebSocketListener {
    void onOrderAdded(OppOrder oppOrder);

    void onOrderUpdated(OppOrder oppOrder);

    void onOrdersListStatusChanged(int i);
}
