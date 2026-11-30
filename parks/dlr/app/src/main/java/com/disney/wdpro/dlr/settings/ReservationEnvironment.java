package com.disney.wdpro.dlr.settings;

import com.disney.wdpro.service.model.dining.BookingEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.PhotoPassPlusEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TicketSalesEnvironment;
import com.disney.wdpro.ticket_sales_base_lib.business.TosEnvironment;
import com.disney.wdpro.ticketsandpasses.service.model.TicketsAndPassesEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public class ReservationEnvironment extends com.disney.wdpro.park.settings.t implements TicketsAndPassesEnvironment, TicketSalesEnvironment, BookingEnvironment, PhotoPassPlusEnvironment, TosEnvironment {
    private String CMSUrl;
    private String bookingServiceUrl;
    private String cmeReservationsUrl;
    private String dineBookingBaseUrl;
    private String entitlementViewAssemblyServiceUrl;
    private String itineraryServiceBaseUrl;
    private String lexVasServiceUrl;
    private String mobileWebPhotoPassUrl;
    private String ndreDetailsUrl;
    private String productFinderUrl;
    private String tickeratorSessionServiceUrl;
    private String ticketManagementServiceUrl;
    private String ticketSalesCancelOrderUrl;
    private String ticketSalesCmsUrl;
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

    public ReservationEnvironment(com.disney.wdpro.commons.i18n.a aVar) {
        super(aVar);
    }

    public String getBookingUrl() {
        return this.bookingServiceUrl;
    }

    public String getCMEReservationsUrl() {
        return this.cmeReservationsUrl;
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

    public String getProductFinderUrl() {
        return this.productFinderUrl;
    }

    public String getTickeratorSessionUrl() {
        return this.tickeratorSessionServiceUrl;
    }

    public String getTicketCommerceScriptletUrl() {
        return null;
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
        return this.ticketSalesCmsUrl;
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
