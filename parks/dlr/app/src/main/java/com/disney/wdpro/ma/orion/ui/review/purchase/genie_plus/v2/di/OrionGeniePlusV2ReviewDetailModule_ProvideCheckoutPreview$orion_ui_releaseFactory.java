package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di;

import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionGeniePlusV2ReviewDetailModule_ProvideCheckoutPreview$orion_ui_releaseFactory implements e<PaymentFragment.Checkout> {
    private final OrionGeniePlusV2ReviewDetailModule module;

    private OrionGeniePlusV2ReviewDetailModule_ProvideCheckoutPreview$orion_ui_releaseFactory(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        this.module = orionGeniePlusV2ReviewDetailModule;
    }

    public static OrionGeniePlusV2ReviewDetailModule_ProvideCheckoutPreview$orion_ui_releaseFactory create(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return new OrionGeniePlusV2ReviewDetailModule_ProvideCheckoutPreview$orion_ui_releaseFactory(orionGeniePlusV2ReviewDetailModule);
    }

    public static PaymentFragment.Checkout provideCheckoutPreview$orion_ui_release(OrionGeniePlusV2ReviewDetailModule orionGeniePlusV2ReviewDetailModule) {
        return (PaymentFragment.Checkout) i.e(orionGeniePlusV2ReviewDetailModule.provideCheckoutPreview$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PaymentFragment.Checkout m859get() {
        return provideCheckoutPreview$orion_ui_release(this.module);
    }
}
