package com.disney.wdpro.opp.dine.data.services.order.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes14.dex */
public interface OrderArrivalWindow extends Serializable {
    String getBookingId();

    int getEarlyGracePeriod();

    String getEndDateTime();

    int getLateGracePeriod();

    String getOfferId();

    String getStartDateTime();
}
