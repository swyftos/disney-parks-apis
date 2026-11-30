package com.disney.wdpro.android.mdx.application.settings;

import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.park.settings.t;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TosEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;

/* JADX INFO: loaded from: classes32.dex */
public class b extends t implements TicketsAndPassesEnvironment, TicketSalesEnvironment, BookingEnvironment, PhotoPassPlusEnvironment, TosEnvironment, CommerceCheckoutEnvironment {
    private String CMSUrl;
    private String bookingServiceUrl;
    private String bookingServiceValidationUrl;
    private String dineBookingBaseUrl;
    private String entitlementViewAssemblyServiceUrl;
    private String itineraryServiceBaseUrl;
    private String lexVasServiceUrl;
    private String mobileWebPhotoPassUrl;
    private String ndreDetailsUrl;
    protected String paymentsEnv;
    private String productFinderUrl;
    private long salesChatAnnualPassEngagementId;
    private long salesChatCampaignId;
    private long salesChatSpecialEventsEngagementId;
    private long salesChatTicketSalesEngagementId;
    private String tickeratorSessionServiceUrl;
    private String ticketCommerceScriptletUrl;
    private String ticketManagementServiceUrl;
    private String ticketSalesCancelOrderUrl;
    private String ticketSalesCreateOrderUrl;
    private String ticketSalesDatedTicketProductsServiceUrl;
    private String ticketSalesExpressCheckoutUrl;
    private String ticketSalesLexVASExtUrl;
    private String ticketSalesLexVASUrl;
    private String ticketSalesMonthlyContractUrl;
    private String ticketSalesPaymentMiddleWareNewTransactionUrl;
    private String ticketSalesProductServiceUrl;
    private String ticketSalesRemoteConfigUrl;
    private String ticketSalesTosCreateOrderUrl;
    private String ticketSalesTosFreezeOrderUrl;
    private String ticketSalesTosGetOrderUrl;

    public b(com.disney.wdpro.commons.i18n.a aVar) {
        super(aVar);
    }

    public String getBookingServiceValidationUrl() {
        return this.bookingServiceValidationUrl;
    }

    public String getBookingUrl() {
        return this.bookingServiceUrl;
    }

    public String getCMEReservationsUrl() {
        return null;
    }

    public String getCMSUrl() {
        return this.CMSUrl;
    }

    public String getDineBookingBaseUrl() {
        return this.dineBookingBaseUrl;
    }

    public String getEntitlementViewAssemblyServiceUrl() {
        return this.entitlementViewAssemblyServiceUrl;
    }

    public String getItineraryServiceBaseUrl() {
        return this.itineraryServiceBaseUrl;
    }

    public String getLexVasServiceUrl() {
        return this.lexVasServiceUrl;
    }

    public String getMobileWebPhotoPassPlusUrl() {
        return this.mobileWebPhotoPassUrl;
    }

    public String getNdreDetailsUrl() {
        return this.ndreDetailsUrl;
    }

    public PaymentsEnvironment.PaymentServiceEnv getPaymentServiceEnvironment() {
        return PaymentsEnvironment.PaymentServiceEnv.valueOf(this.paymentsEnv);
    }

    public String getProductFinderUrl() {
        return this.productFinderUrl;
    }

    public String getResidencyValidationUrl() {
        return null;
    }

    public long getSalesChatAnnualPassEngagementId() {
        return this.salesChatAnnualPassEngagementId;
    }

    public long getSalesChatCampaignId() {
        return this.salesChatCampaignId;
    }

    public long getSalesChatSpecialEventsEngagementId() {
        return this.salesChatSpecialEventsEngagementId;
    }

    public long getSalesChatTicketSalesEngagementId() {
        return this.salesChatTicketSalesEngagementId;
    }

    public String getSite() {
        return "wdw";
    }

    public String getTickeratorSessionUrl() {
        return this.tickeratorSessionServiceUrl;
    }

    public String getTicketCommerceScriptletUrl() {
        return this.ticketCommerceScriptletUrl;
    }

    public String getTicketManagementServiceUrl() {
        return this.ticketManagementServiceUrl;
    }

    public String getTicketSalesBaseUrl() {
        return getServiceBaseUrl();
    }

    public String getTicketSalesCancelOrderUrl() {
        return this.ticketSalesCancelOrderUrl;
    }

    public String getTicketSalesCmsUrl() {
        return null;
    }

    public String getTicketSalesCreateOrderUrl() {
        return this.ticketSalesCreateOrderUrl;
    }

    public String getTicketSalesDatedTicketProductsServiceUrl() {
        return this.ticketSalesDatedTicketProductsServiceUrl;
    }

    public String getTicketSalesExpressCheckoutUrl() {
        return this.ticketSalesExpressCheckoutUrl;
    }

    public String getTicketSalesLexVASExtUrl() {
        return this.ticketSalesLexVASExtUrl;
    }

    public String getTicketSalesLexVASUrl() {
        return this.ticketSalesLexVASUrl;
    }

    public String getTicketSalesMonthlyContractUrl() {
        return this.ticketSalesMonthlyContractUrl;
    }

    public String getTicketSalesPaymentMiddleWareNewTransactionUrl() {
        return this.ticketSalesPaymentMiddleWareNewTransactionUrl;
    }

    public String getTicketSalesProductServiceUrl() {
        return this.ticketSalesProductServiceUrl;
    }

    public String getTicketSalesRemoteConfigUrl() {
        return this.ticketSalesRemoteConfigUrl;
    }

    public String getTicketSalesTosCreateOrderUrl() {
        return this.ticketSalesTosCreateOrderUrl;
    }

    public String getTicketSalesTosFreezeOrderUrl() {
        return this.ticketSalesTosFreezeOrderUrl;
    }

    public String getTicketSalesTosGetOrderUrl() {
        return this.ticketSalesTosGetOrderUrl;
    }

    public String getTicketTransferServiceUrl() {
        return null;
    }
}
