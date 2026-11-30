package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface CreateTicketOrderInteractor {
    CheckoutBody createTicketOrderForCommerceCheckout(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list);

    TicketOrder createTicketOrderForUnifiedCheckout(EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z);
}
