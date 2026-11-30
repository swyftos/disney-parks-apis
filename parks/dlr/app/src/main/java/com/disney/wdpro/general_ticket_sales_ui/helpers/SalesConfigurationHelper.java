package com.disney.wdpro.general_ticket_sales_ui.helpers;

import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class SalesConfigurationHelper {

    @Inject
    a appVersionUtils;

    @Inject
    RemoteConfiguration remoteConfiguration;

    @Inject
    SalesConfigurationHelper() {
    }

    public AnalyticsConfiguration getAnalyticsConfiguration(boolean z) {
        return new AnalyticsConfiguration("TktSales", "commerce/tktsales/", z);
    }

    public ConfirmationConfiguration getConfirmationConfiguration() {
        ConfirmationConfiguration.Builder builderAddSection = new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.TICKET_BRICK).addSection(ConfirmationPresenterSection.ORDER_PENDING).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.BLOCKOUT_CALENDAR).addSection(ConfirmationPresenterSection.CONFIRMATION_EXIT_CTA).addSection(ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addSection(ConfirmationPresenterSection.FINE_PRINT);
        builderAddSection.withResetEntryPoint();
        return builderAddSection.build();
    }

    public ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        ReviewAndPurchaseConfiguration.Builder builderAddSection = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResetFlowEnabled().withSalesChatButton(this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForTicketSalesMobileSalesChat", String.class), false)).addSection(ReviewAndPurchasePresenterSection.SUMMARY).addSection(ReviewAndPurchasePresenterSection.ASSIGN_GUEST);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderAddSection.addSection(ReviewAndPurchasePresenterSection.TOTAL);
        return builderAddSection.build();
    }

    public UniversalCheckoutAnalyticsConfiguration getUCAnalyticsConfiguration() {
        return new UniversalCheckoutAnalyticsConfiguration("TktSales", "commerce/tktsales/");
    }
}
