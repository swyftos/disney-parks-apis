package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.ticketcommerce.mvp.models.RelatedProduct;
import com.disney.wdpro.ticketcommerce.ui.model.ConfigureTicketSelection;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface CheckoutBodyInteractor {

    public static class RelationshipProductEvent extends t<List<RelatedProduct>> {
    }

    TicketOrder buildUnifiedCheckoutBody(ConfigureTicketSelection configureTicketSelection);
}
