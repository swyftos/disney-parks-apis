package com.disney.wdpro.ma.orion.payments.ui.dpay.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.button.OrionPaymentBtnFragment;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_payments_releaseFactory implements e<OrionPaymentBtnFragment> {
    private final OrionDPayFragmentProviderModule module;

    private OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_payments_releaseFactory(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule) {
        this.module = orionDPayFragmentProviderModule;
    }

    public static OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_payments_releaseFactory create(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule) {
        return new OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_payments_releaseFactory(orionDPayFragmentProviderModule);
    }

    public static OrionPaymentBtnFragment provideDPayFragment$orion_payments_release(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule) {
        return (OrionPaymentBtnFragment) i.e(orionDPayFragmentProviderModule.provideDPayFragment$orion_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentBtnFragment m20get() {
        return provideDPayFragment$orion_payments_release(this.module);
    }
}
