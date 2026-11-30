package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.TicketOrderItem;
import com.disney.wdpro.bookingservices.model.annualpass.AnnualPassesCheckoutBody;
import com.google.common.collect.t2;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class APFinePrintDelegate implements FinePrintDelegate {
    private AnnualPassesCheckoutBody annualPassesCheckoutBody;

    public APFinePrintDelegate(CheckoutBody checkoutBody) {
        this.annualPassesCheckoutBody = (AnnualPassesCheckoutBody) checkoutBody;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.FinePrintDelegate
    public String getFinePrint() {
        List<TicketOrderItem> ticketOrderItemList = this.annualPassesCheckoutBody.getTicketOrderItemList();
        StringBuilder sb = new StringBuilder();
        HashSet hashSetG = t2.g();
        for (TicketOrderItem ticketOrderItem : ticketOrderItemList) {
            if (hashSetG.add(ticketOrderItem.getProductTypeId()) && ticketOrderItem.getPolicyMap() != null) {
                for (PolicyItem policyItem : ticketOrderItem.getPolicyMap().values()) {
                    sb.append(policyItem.getPolicyTitle());
                    sb.append(policyItem.getPolicyBody());
                }
            }
        }
        return sb.toString();
    }
}
