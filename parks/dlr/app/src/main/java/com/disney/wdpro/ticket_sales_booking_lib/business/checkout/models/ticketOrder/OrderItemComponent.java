package com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ticketOrder;

import com.google.common.base.p;
import java.io.Serializable;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public interface OrderItemComponent extends Serializable {
    public static final long serialVersionUID = 1;

    p<String> getCalendarId();

    String getItemName();

    Set<String> getProductInstanceIds();

    int getQuantity();
}
