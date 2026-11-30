package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideCheckoutPreview$orion_ui_releaseFactory implements e<PaymentFragment.Checkout> {
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideCheckoutPreview$orion_ui_releaseFactory(OrionReviewSelectionModule orionReviewSelectionModule) {
        this.module = orionReviewSelectionModule;
    }

    public static OrionReviewSelectionModule_ProvideCheckoutPreview$orion_ui_releaseFactory create(OrionReviewSelectionModule orionReviewSelectionModule) {
        return new OrionReviewSelectionModule_ProvideCheckoutPreview$orion_ui_releaseFactory(orionReviewSelectionModule);
    }

    public static PaymentFragment.Checkout provideCheckoutPreview$orion_ui_release(OrionReviewSelectionModule orionReviewSelectionModule) {
        return (PaymentFragment.Checkout) i.e(orionReviewSelectionModule.provideCheckoutPreview$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentFragment.Checkout m904get() {
        return provideCheckoutPreview$orion_ui_release(this.module);
    }
}
