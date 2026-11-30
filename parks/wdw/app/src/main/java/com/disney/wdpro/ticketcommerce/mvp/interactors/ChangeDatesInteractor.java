package com.disney.wdpro.ticketcommerce.mvp.interactors;

import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.models.TicketOrder;
import com.disney.wdpro.commercecheckout.ui.mvp.model.ImportantDetails;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.ChangeDatesData;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.ImportantDetailsData;
import com.disney.wdpro.ticketcommerce.mvp.models.MobilePolicy;
import com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.disney.wdpro.ticketcommerce.mvp.models.ProductPricing;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes28.dex */
public interface ChangeDatesInteractor {

    public static class ChangeDateResponseEvent extends t<ChangeDatesData> {
        private Calendar endDate;
        private Calendar startDate;

        public Calendar getEndDate() {
            return this.endDate;
        }

        public Calendar getStartDate() {
            return this.startDate;
        }

        public void setEndDate(Calendar calendar) {
            this.endDate = calendar;
        }

        public void setStartDate(Calendar calendar) {
            this.startDate = calendar;
        }
    }

    boolean areDatesSameMonth(Date date, Date date2);

    CheckoutBody createTicketOrderForCommerceCheckout();

    TicketOrder createTicketOrderForUnifiedCheckout(boolean z);

    @UIEvent
    ChangeDateResponseEvent fetchChangeDateOptions(Calendar calendar, Calendar calendar2, boolean z, boolean z2);

    AuthenticationManager getAuthenticationManager();

    ChangeDatesData getChangeDatesData();

    String getCheckoutButtonText();

    String getContinueButtonText();

    String getCostToChangeFromPricingText();

    String getCostToChangeString();

    int getCurrentNumberOfDays();

    EligibleProduct getCurrentProduct();

    Date getCurrentProductValidEndDate();

    EligibleProduct getCurrentSelectedProduct();

    String getDisclaimerText();

    Calendar getEndDateCalendar(Calendar calendar, int i);

    String getFlexCurrentSelectionDescription();

    String getFlexDescription();

    List<ImportantDetails> getImportantDetails(ImportantDetailsData importantDetailsData);

    String getMakeMoreChangesButtonText();

    Calendar getMaxCalendarDate();

    Map<String, MobilePolicy> getMobilePolicyMaps();

    EligibleProduct getModifiedIotaProduct();

    ModsDataContainer getModsDataContainer();

    Calendar getNextMonth(Calendar calendar);

    List<AgeGroupCount> getPartyMixList();

    Calendar getPreviousMonth(Calendar calendar);

    ProductPricing getPricing(Date date);

    List<PricingPerSku> getPricingPerSku(Date date);

    Calendar getStartDateCalendar(Calendar calendar, int i);

    String getSubmitButtonText();

    String getTitle();

    String getTrayDate(String str, String str2, boolean z);

    String getTrayDateParkSpecific(String str);

    String getTrayDateRange();

    String getTrayDateRange1Day();

    String getTrayDisclaimer();

    String getTrayFromPriceString();

    String getTrayLink();

    String getTrayLinkText();

    String getTraySelectionNew();

    String getTraySelectionOriginal();

    ProductPricing getUpdatedProductPricing();

    void init(ModsDataContainer modsDataContainer);

    boolean isCurrentProductFlex();

    boolean isCurrentSelectedProductFlex();

    boolean isFlexOptionAvailable();

    boolean isIOTATicket();

    boolean isMakeMoreChangesButtonEnabled();

    boolean isOriginalSelection();

    boolean isOriginalSelectionDate(Date date);

    boolean isParkSpecificTicket();

    boolean isStopSaleAllowedForDate(Date date);

    void resetCurrentSelectedProductStartDate();

    void setCurrentProduct();

    void setMobilePolicyMap(Map<String, MobilePolicy> map);

    void setModifiedIotaProduct();

    void setPark();

    void setShouldRefreshHub(boolean z);

    void updateCurrentProduct(ProductPricing productPricing, Date date);

    void updateCurrentProduct(Calendar calendar);

    void updateCurrentProduct(boolean z);

    void updateCurrentSelectedProductToNonFlex();
}
