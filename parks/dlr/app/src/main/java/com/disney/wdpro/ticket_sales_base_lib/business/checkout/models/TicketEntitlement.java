package com.disney.wdpro.ticket_sales_base_lib.business.checkout.models;

import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.google.common.base.p;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public interface TicketEntitlement {
    String getBarcodeId();

    String getGuestName();

    String getParticipantId();

    p<DisplayNameMap.DisplayName> getTicketCaption();

    p<DisplayNameMap.DisplayName> getTicketName();

    p<DisplayNameMap.DisplayName> getTicketSubCaption();
}
