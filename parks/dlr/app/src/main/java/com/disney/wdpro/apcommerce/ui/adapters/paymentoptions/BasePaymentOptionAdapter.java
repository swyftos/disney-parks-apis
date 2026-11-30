package com.disney.wdpro.apcommerce.ui.adapters.paymentoptions;

import androidx.collection.m1;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsCommerceFlow;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.TextAdapter;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.model.MultiplePaymentOption;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.commons.adapter.e;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class BasePaymentOptionAdapter extends com.disney.wdpro.commons.adapter.b implements SelectPaymentOptionAdapter.PaymentOptionListener {
    private static final int DELEGATES_INIT_SIZE = 2;
    protected AnalyticsCommerceFlow analyticsCommerceFlow;
    protected boolean isPayMonthly;
    protected boolean isResidentAndAdult;
    protected PassesResourceManager passesResourceManager;
    protected PaymentOptionAdapterListener paymentOptionAdapterListener;

    public interface PaymentOptionAdapterListener {
        void enablePurchaseAndReview(boolean z);
    }

    public BasePaymentOptionAdapter(PaymentOptionAdapterListener paymentOptionAdapterListener, PassesResourceManager passesResourceManager) {
        this(paymentOptionAdapterListener, passesResourceManager, null);
    }

    private void initBaseDelegates() {
        m1 m1Var = new m1(getDelegatesInitialSize());
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(RecyclerViewConstants.SAVINGS_DISCLAIMER_ITEM, new TextAdapter(R.layout.generic_text_view_item, R.id.generic_textview));
        ((e) this).delegateAdapters.k(RecyclerViewConstants.PAYMENT_OPTION_TYPE_ITEM, new SelectPaymentOptionAdapter(R.layout.item_payment_option, this, this.passesResourceManager, this.analyticsCommerceFlow));
    }

    protected int getDelegatesInitialSize() {
        return ((e) this).delegateAdapters.o();
    }

    public void initPaymentOptions(MultiplePaymentOption multiplePaymentOption) {
        ((e) this).items.add(multiplePaymentOption);
    }

    public boolean isPayMonthly() {
        return this.isPayMonthly;
    }

    public void onPayFullSelected(MultiplePaymentOption multiplePaymentOption) {
        multiplePaymentOption.setAcceptTermsSelected(false);
        multiplePaymentOption.setPayMonthly(false);
        int iIndexOf = ((e) this).items.indexOf(multiplePaymentOption);
        if (iIndexOf >= 0) {
            notifyItemChanged(iIndexOf);
        }
        this.isPayMonthly = false;
        this.isResidentAndAdult = false;
        updateReviewAndPurchase();
    }

    public void onPayMonthlySelected(MultiplePaymentOption multiplePaymentOption, boolean z) {
        multiplePaymentOption.setPayMonthly(true);
        multiplePaymentOption.setAcceptTermsSelected(z);
        this.isPayMonthly = true;
        this.isResidentAndAdult = z;
        updateReviewAndPurchase();
    }

    public void onResidentCheckboxStateChange(boolean z, MultiplePaymentOption multiplePaymentOption) {
        multiplePaymentOption.setAcceptTermsSelected(z);
        this.isResidentAndAdult = z;
        updateReviewAndPurchase();
    }

    protected boolean shouldEnableReviewAndPurchase() {
        return !this.isPayMonthly || this.isResidentAndAdult;
    }

    protected void updateReviewAndPurchase() {
        PaymentOptionAdapterListener paymentOptionAdapterListener = this.paymentOptionAdapterListener;
        if (paymentOptionAdapterListener != null) {
            paymentOptionAdapterListener.enablePurchaseAndReview(shouldEnableReviewAndPurchase());
        }
    }

    public BasePaymentOptionAdapter(PaymentOptionAdapterListener paymentOptionAdapterListener, PassesResourceManager passesResourceManager, AnalyticsCommerceFlow analyticsCommerceFlow) {
        this.isPayMonthly = true;
        this.paymentOptionAdapterListener = paymentOptionAdapterListener;
        this.passesResourceManager = passesResourceManager;
        this.analyticsCommerceFlow = analyticsCommerceFlow;
        initBaseDelegates();
    }
}
