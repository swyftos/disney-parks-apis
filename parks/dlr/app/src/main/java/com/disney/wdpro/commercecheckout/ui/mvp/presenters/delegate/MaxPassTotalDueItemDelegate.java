package com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate;

import com.disney.wdpro.bookingservices.helper.PriceHelper;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.Pricing;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.ui.TotalDueModuleHelper;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commercecheckout.ui.managers.CommerceCheckoutDataManager;
import com.disney.wdpro.commercecheckout.ui.mvp.model.TotalDueItem;
import com.disney.wdpro.commercecheckout.util.PriceUtils;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class MaxPassTotalDueItemDelegate implements TotalDueItemDelegate {
    private PriceHelper priceHelper;

    public MaxPassTotalDueItemDelegate(PriceHelper priceHelper) {
        this.priceHelper = priceHelper;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.TotalDueItemDelegate
    public TotalDueItem createTotalDueItem(CheckoutBody checkoutBody, CommerceCheckoutDataManager.CreateOrderResponseEvent createOrderResponseEvent, CommerceCheckoutResourceProvider commerceCheckoutResourceProvider, CheckoutResourceManager checkoutResourceManager, Pricing pricing) {
        return new TotalDueItem(commerceCheckoutResourceProvider.getTotalOrderPrice(), this.priceHelper.getDisplayPrice(pricing.getSubtotal()), commerceCheckoutResourceProvider.getTaxText(), this.priceHelper.getDisplayPrice(pricing.getTax()), checkoutResourceManager.getString(checkoutBody, "paymentSummaryFullTotalDue"), PriceUtils.buildPriceSpannableForAnnualPasses(this.priceHelper.getDisplayPrice(pricing.getTotal())), TotalDueModuleHelper.isSubtotalOrTaxEqualToZero(pricing), commerceCheckoutResourceProvider.isShowRefundableDisclaimer(), checkoutResourceManager.getString(checkoutBody, CheckoutCouchbaseConstants.PAYMENT_CURRENCY_DISCLAIMER), commerceCheckoutResourceProvider.getMaxPassNotRefundableText());
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.presenters.delegate.TotalDueItemDelegate
    public List<CreateOrderModel.Policy> getPolicies(CreateOrderModel createOrderModel) {
        ArrayList arrayListI = n1.i();
        for (CreateOrderModel.Policy policy : createOrderModel.getMaxPassPolicies()) {
            if (!policy.getDescriptions().isEmpty()) {
                policy.setPolicyTitle("");
                arrayListI.add(policy);
            }
        }
        return arrayListI;
    }
}
