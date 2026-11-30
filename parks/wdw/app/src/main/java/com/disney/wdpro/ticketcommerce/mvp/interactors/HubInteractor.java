package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import com.disney.wdpro.ticketsandpasses.service.model.evas.ListOfEntitlementsResponse;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;

/* JADX INFO: loaded from: classes28.dex */
public interface HubInteractor extends EligibleProductsInteractor {

    public static class HubConfigurationResponseEvent extends t<GroupingResponse.Configuration> {
    }

    boolean canMakeChanges();

    CheckoutBody createTicketOrderForCommerceCheckout();

    TicketOrder createTicketOrderForUnifiedCheckout(boolean z);

    @UIEvent
    HubConfigurationResponseEvent fetchHubConfiguration(Boolean bool);

    AuthenticationManager getAuthenticationManager();

    String getChangeParkCurrentSelection();

    String getChangeParkPreviousSelection();

    String getChangePartyTitle();

    String getCheckoutButtonText();

    EligibleProduct getCurrentProduct();

    String getDisclaimerText();

    GroupingResponse.Configuration getHubConfiguration();

    ModsDataContainer getModsDataContainer();

    int getNumberOfDaysModuleCurrentSelection();

    int getNumberOfDaysModulePreviousSelection();

    String getOriginalTicketCms();

    ProductPricing getPricingAfterServiceUpdate();

    String getRequestedChangeCms();

    String getScreenTitle();

    String getSubmitButtonText();

    String getTicketTypeModuleCurrentSelection();

    String getTicketTypeModulePreviousSelection();

    ProductPricing getTotalCurrentTicketSelection();

    String getUnavailableText();

    String getUndoChangesButtonText();

    String getValidTicketModuleCurrentEndDate();

    String getValidTicketModuleCurrentStartDate();

    String getValidTicketModulePreviousEndDate();

    String getValidTicketModulePreviousStartDate();

    boolean hasChangedNumberOfDays();

    boolean hasChangedParks();

    boolean hasChangedTicketType();

    boolean hasChangedToFlexTicket();

    boolean hasChangedValidityEndDate();

    boolean hasChangedValidityStartDate();

    boolean hasCurrentProductFacilityId();

    boolean hasCurrentSelectionFlexibleDates();

    boolean hasOriginalProductFacilityId();

    boolean hasSameAddOnId();

    boolean hasSameEntitlementMap();

    void init(ModsDataContainer modsDataContainer, ListOfEntitlementsResponse listOfEntitlementsResponse, String str);

    boolean isCurrentSelectionOneDayTicket();

    boolean isIotaTicket();

    boolean isOriginalSelection();

    boolean isPreviousSelectionOneDayTicket();

    void setCurrentProduct(EligibleProduct eligibleProduct);

    void setShouldRefreshHub(boolean z);

    boolean shouldShowParkSelectionOption();

    boolean shouldUndoChanges();

    void undoChanges();
}
