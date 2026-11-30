package com.disney.wdpro.ticket_sales_managers.util;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.base_sales_ui_lib.EntitlementType;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassCardInfo;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassCheckoutBody;
import com.disney.wdpro.bookingservices.model.maxpass.MaxPassOrderItem;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutLauncher;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.DlrCommerceCheckoutResourceProvider;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyDescription;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_managers.R;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProduct;
import com.disney.wdpro.ticket_sales_managers.models.MaxPassProductGroup;
import com.google.common.collect.i1;
import com.google.common.collect.i3;
import com.google.common.collect.q1;
import com.google.common.collect.t1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes13.dex */
public class CommerceCheckoutMaxPassIntentProvider {
    private int maxEntitlementsToUpgrade;

    @Inject
    public CommerceCheckoutMaxPassIntentProvider() {
    }

    private CheckoutConfig buildCheckoutConfig(MaxPassProductGroup maxPassProductGroup, Context context, i1<TicketUpgradeEntitlement> i1Var, Calendar calendar, boolean z) {
        return new CheckoutConfig.Builder().setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(getConfirmationConfiguration()).setAnalyticsConfiguration(getAnalyticsConfiguration(z)).setCheckoutBody(createMaxPassCheckoutBody(maxPassProductGroup, i1Var)).setSellableOnDate(calendar).setCommerceCheckoutResourceProvider(DlrCommerceCheckoutResourceProvider.getCommerceResourceProvider(context).setReviewAndPurchaseTitle(context.getString(R.string.review_and_purchase_title)).setPurchaseButtonText(context.getString(R.string.purchase_button_text)).setShowTicketBrickAgeGroup(true).build()).build();
    }

    private ExitCtaAction buildExitCtaAction(i1<TicketUpgradeEntitlement> i1Var) {
        return new ExitCtaAction.Builder().setTextResource(i1Var.size() > this.maxEntitlementsToUpgrade ? R.string.continue_button : R.string.ticket_sales_order_confirmation_make_fast_pass_selection).setActionForAnalytics("MyTickets").build();
    }

    private MaxPassCheckoutBody createMaxPassCheckoutBody(MaxPassProductGroup maxPassProductGroup, i1<TicketUpgradeEntitlement> i1Var) {
        if (maxPassProductGroup.getMaxPassProductList().isEmpty()) {
            throw new IllegalArgumentException("The MaxPass product list should not be empty");
        }
        List<MaxPassOrderItem> listCreateMaxPassOrderItemList = createMaxPassOrderItemList(maxPassProductGroup, i1Var);
        MaxPassCardInfo maxPassCardInfo = new MaxPassCardInfo(maxPassProductGroup.getTitleHtml(), maxPassProductGroup.getSubTitleHtml(), maxPassProductGroup.getPricePerItem(), maxPassProductGroup.getCurrency(), 1);
        Iterator<MaxPassProduct> it = maxPassProductGroup.getMaxPassProductList().iterator();
        while (it.hasNext()) {
            for (Policy policy : it.next().getPolicyList()) {
                if (PolicyGroup.TERMS_OF_USE.equals(policy.getGroup())) {
                    for (PolicyDescription policyDescription : policy.getDescriptions().values()) {
                        maxPassCardInfo.addPolicy(policyDescription.getKey(), new PolicyItem(ResidentOffersDataFactory.EMPTY_STRING, policyDescription.getText(), (List) null));
                    }
                }
            }
        }
        return new MaxPassCheckoutBody(maxPassProductGroup.getDestinationId(), maxPassProductGroup.getStoreId(), WebStoreId.DLR_MOBILE.name(), listCreateMaxPassOrderItemList, t1.t(), maxPassCardInfo);
    }

    private List<MaxPassOrderItem> createMaxPassOrderItemList(MaxPassProductGroup maxPassProductGroup, i1<TicketUpgradeEntitlement> i1Var) {
        ArrayList arrayListI = q1.i();
        int i = 0;
        MaxPassProduct maxPassProduct = maxPassProductGroup.getMaxPassProductList().get(0);
        i3 i3VarJ = i1Var.j();
        while (i3VarJ.hasNext()) {
            TicketUpgradeEntitlement ticketUpgradeEntitlement = (TicketUpgradeEntitlement) i3VarJ.next();
            arrayListI.add(new MaxPassOrderItem.Builder(maxPassProduct.getProductInstanceId(), ticketUpgradeEntitlement.getTicketAssignmentLabel(), 1).withProductSKU(maxPassProduct.getProductSKU()).withPerItemSubtotal(maxPassProductGroup.getPricePerItem()).setAnnualPass(EntitlementType.ANNUAL_PASS.equals(ticketUpgradeEntitlement.getEntitlementType())).withAgeGroup(AgeGroup.ALL_AGES.name()).withEntitlementId(ticketUpgradeEntitlement.getEntitlementId()).build());
            i++;
            if (i >= this.maxEntitlementsToUpgrade) {
                break;
            }
        }
        return arrayListI;
    }

    private AnalyticsConfiguration getAnalyticsConfiguration(boolean z) {
        return new AnalyticsConfiguration("FPDigitalBundle", "commerce/digitalbundle/", z);
    }

    private ConfirmationConfiguration getConfirmationConfiguration() {
        return new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.MAX_PASS_TICKET_BRICK).addSection(ConfirmationPresenterSection.ORDER_PENDING).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.MAX_PASS_USABILITY_INFO).addSection(ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addSection(ConfirmationPresenterSection.MAX_PASS_EXIT_CTA).withResetEntryPoint().build();
    }

    private IntentNavigationEntry getExitNavigationIntent() {
        return null;
    }

    private ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        ReviewAndPurchaseConfiguration.Builder builderWithErrorBannerRetryButton = new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResidencyValidation(true).withResetFlowEnabled().withErrorBannerRetryButton();
        builderWithErrorBannerRetryButton.addSection(ReviewAndPurchasePresenterSection.MAXPASS_CARD_SUMMARY);
        builderWithErrorBannerRetryButton.addSection(ReviewAndPurchasePresenterSection.MAXPASS_GUESTS);
        builderWithErrorBannerRetryButton.addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET);
        builderWithErrorBannerRetryButton.addSection(ReviewAndPurchasePresenterSection.MAX_PASS_TOTAL);
        return builderWithErrorBannerRetryButton.build();
    }

    public Intent getIntent(MaxPassProductGroup maxPassProductGroup, Context context, i1<TicketUpgradeEntitlement> i1Var, int i, Calendar calendar, boolean z) {
        this.maxEntitlementsToUpgrade = i;
        return new CheckoutLauncher(context, buildCheckoutConfig(maxPassProductGroup, context, i1Var, calendar, z), buildExitCtaAction(i1Var)).buildCheckoutIntent();
    }
}
