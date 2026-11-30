package com.disney.wdpro.bookingservices.model;

import com.disney.wdpro.payments.models.PaymentsEnvironment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "getTicketSalesCreateOrderUrl", "", "getTicketSalesCancelOrderUrl", "getTicketSalesExpressCheckoutUrl", "getTicketSalesMonthlyContractUrl", "getSalesChatCampaignId", "", "getSalesChatAnnualPassEngagementId", "getSalesChatSpecialEventsEngagementId", "getSalesChatTicketSalesEngagementId", "getResidencyValidationUrl", "getBookingServiceValidationUrl", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface CommerceCheckoutEnvironment extends PaymentsEnvironment {
    @NotNull
    String getBookingServiceValidationUrl();

    @NotNull
    String getResidencyValidationUrl();

    long getSalesChatAnnualPassEngagementId();

    long getSalesChatCampaignId();

    long getSalesChatSpecialEventsEngagementId();

    long getSalesChatTicketSalesEngagementId();

    @NotNull
    String getTicketSalesCancelOrderUrl();

    @NotNull
    String getTicketSalesCreateOrderUrl();

    @NotNull
    String getTicketSalesExpressCheckoutUrl();

    @NotNull
    String getTicketSalesMonthlyContractUrl();
}
