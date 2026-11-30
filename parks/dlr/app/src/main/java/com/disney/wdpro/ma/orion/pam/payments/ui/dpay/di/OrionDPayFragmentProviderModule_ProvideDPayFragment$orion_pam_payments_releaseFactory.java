package com.disney.wdpro.ma.orion.pam.payments.ui.dpay.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory implements e<OrionPamPaymentBtnFragment> {
    private final j<o> crashHelperProvider;
    private final OrionDPayFragmentProviderModule module;

    private OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule, j<o> jVar) {
        this.module = orionDPayFragmentProviderModule;
        this.crashHelperProvider = jVar;
    }

    public static OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory create(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule, j<o> jVar) {
        return new OrionDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory(orionDPayFragmentProviderModule, jVar);
    }

    public static OrionPamPaymentBtnFragment provideDPayFragment$orion_pam_payments_release(OrionDPayFragmentProviderModule orionDPayFragmentProviderModule, o oVar) {
        return (OrionPamPaymentBtnFragment) i.e(orionDPayFragmentProviderModule.provideDPayFragment$orion_pam_payments_release(oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentBtnFragment m137get() {
        return provideDPayFragment$orion_pam_payments_release(this.module, (o) this.crashHelperProvider.get());
    }
}
