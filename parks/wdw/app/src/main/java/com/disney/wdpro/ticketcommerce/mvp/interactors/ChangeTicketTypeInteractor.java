package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeTicketTypeInteractor extends EligibleProductsInteractor {
    GeneralDynamicDescription buildViewDetailsDescription(String str);

    CheckoutBody createTicketOrderForCommerceCheckout();

    TicketOrder createTicketOrderForUnifiedCheckout(boolean z);

    AuthenticationManager getAuthenticationManager();

    String getCheckoutButtonText();

    EligibleProduct getCurrentProduct();

    List<EligibleProduct> getEligibleProducts();

    String getMakeMoreChangesButtonText();

    EligibleProduct getModifiedIotaProduct();

    ModsDataContainer getModsDataContainer();

    String getScreenTitle();

    String getStopSaleExplanation();

    String getSubmitButtonText();

    ProductPricing getUpdatedProductPricing();

    String getViewDetailsTitle();

    void init(ModsDataContainer modsDataContainer);

    boolean isCheckoutEnabled();

    boolean isMakeMoreChangesButtonEnabled();

    boolean isOriginalSelection();

    void selectProduct(String str);

    void setCurrentProduct();

    void setEligibleProducts(List<EligibleProduct> list);

    void setShouldRefreshHub(boolean z);

    void updateCurrentEligibleProduct(String str);
}
