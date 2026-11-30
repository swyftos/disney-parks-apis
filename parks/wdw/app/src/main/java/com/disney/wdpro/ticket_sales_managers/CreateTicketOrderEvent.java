package com.disney.wdpro.ticket_sales_managers;

import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.ticket_sales_base_lib.ResponseEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.DataStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;

/* JADX INFO: loaded from: classes13.dex */
public class CreateTicketOrderEvent extends ResponseEvent<DataStatus> {
    private Long ticketOrderFormId;

    public CreateTicketOrderEvent(TicketOrderForm ticketOrderForm, DataStatus dataStatus) {
        this.ticketOrderFormId = null;
        if (ticketOrderForm != null) {
            this.ticketOrderFormId = Long.valueOf(ticketOrderForm.getFormId());
        }
        super.setResult(dataStatus);
    }

    public Long getOrderFormId() {
        return this.ticketOrderFormId;
    }

    public boolean isSuccess() {
        return getPayload() == DataStatus.SUCCESS;
    }

    public void setResult(boolean z) {
        throw new UnsupportedOperationException("Use setResult(DataStatus)");
    }

    public void setResult(e0<DataStatus> e0Var) {
        throw new UnsupportedOperationException("Use setResult(DataStatus)");
    }
}
