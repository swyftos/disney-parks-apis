package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeParkInteractor extends EligibleProductsInteractor {
    TicketOrder createTicketOrderForUnifiedCheckout(boolean z);

    AuthenticationManager getAuthenticationManager();

    String getCancelButtonText();

    String getCheckoutButtonText();

    String getCostPerTicket();

    String getCostToChange();

    String getCostToChangeFromPricingText();

    EligibleProduct getCurrentProduct();

    String getExplanation();

    String getMakeMoreChangesButtonText();

    EligibleProduct getModifiedIotaProduct();

    String getNoCostPerTicket();

    List<ThemeParkInformation> getParksList();

    List<AgeGroupCount> getPartyMixList();

    ProductPricing getPricing();

    String getPricingSumAdultQty();

    String getPricingSumChildQty();

    String getPricingSumDetails1Day();

    String getPricingSumDetailsMultiDay();

    String getPricingSumSubtotal();

    String getPricingSumTax();

    String getPricingSumUSD();

    String getSelectYourParkTitle();

    String getStopSaleExplanation();

    String getSubmitButtonText();

    String getTitle();

    String getUnavailable();

    ProductPricing getUpdatedProductPricing();

    boolean hasCurrentProductFacilityId();

    void init(ModsDataContainer modsDataContainer);

    boolean isIotaTicket();

    boolean isMakeMoreChangesButtonEnabled();

    boolean isOriginalSelection();

    void selectProduct(String str);

    void setCurrentProduct();

    void setEligibleProducts(List<EligibleProduct> list);

    void setModifiedIotaProduct();

    void setShouldRefreshHub(boolean z);

    void updateCurrentEligibleProduct(String str);
}
