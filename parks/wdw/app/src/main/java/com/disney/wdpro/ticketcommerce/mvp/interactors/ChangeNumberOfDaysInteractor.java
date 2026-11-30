package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeNumberOfDaysInteractor extends EligibleProductsInteractor {
    CheckoutBody createTicketOrderForCommerceCheckout();

    TicketOrder createTicketOrderForUnifiedCheckout(boolean z);

    AuthenticationManager getAuthenticationManager();

    String getCheckoutButtonText();

    int getCurrentNumberOfDays();

    EligibleProduct getCurrentProduct();

    String getMakeMoreChangesButtonText();

    EligibleProduct getModifiedIotaProduct();

    ModsDataContainer getModsDataContainer();

    int getNumberOfDaysSelected();

    int getOriginalNumberOfDays();

    List<EligibleProduct> getProducts();

    String getScreenTitle();

    String getSubmitButtonText();

    ProductPricing getUpdatedProductPricing();

    void init(ModsDataContainer modsDataContainer);

    boolean isCheckoutEnabled();

    boolean isMakeMoreChangesButtonEnabled();

    boolean isOriginalSelection();

    void setCurrentProduct();

    void setNumberOfDaysSelected(int i);

    void setPark();

    void setShouldRefreshHub(boolean z);

    void updateCurrentEligibleProduct(int i);
}
