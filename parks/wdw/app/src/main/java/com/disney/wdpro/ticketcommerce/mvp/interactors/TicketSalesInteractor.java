package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.CMSContent;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductListingResponse;
import com.disney.wdpro.ticketcommerce.mvp.models.SellableProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.TicketSalesContentData;
import com.disney.wdpro.ticketcommerce.ui.managers.TicketCommerceDataManager;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface TicketSalesInteractor extends TicketCommerceDataManager {

    public static class TicketSalesHeroImageEvent extends t<String> {
    }

    public static class TicketSalesResponseEvent extends t<ProductListingResponse> {
        private String productId;

        public String getProductId() {
            return this.productId;
        }

        public void setProductId(String str) {
            this.productId = str;
        }
    }

    void clearProducts();

    @UIEvent
    TicketSalesResponseEvent fetchData(String str, String str2);

    @UIEvent
    TicketSalesHeroImageEvent fetchHeroImage(String str);

    List<String> getAffiliationList();

    CMSContent getCmsContent();

    String getListingDescriptionCmsContent();

    SellableProduct getSellableProductById(String str);

    TicketSalesContentData getTicketSalesContentData();

    boolean isResidentOffersEnabled();

    boolean isUserAuthenticated();
}
