package com.disney.wdpro.ma.orion.pam.payments.ui.di;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.button.OrionPamPaymentBtnFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory implements e<OrionPamPaymentBtnFragment> {
    private final j<o> crashHelperProvider;
    private final OrionPamDPayFragmentProviderModule module;

    private OrionPamDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory(OrionPamDPayFragmentProviderModule orionPamDPayFragmentProviderModule, j<o> jVar) {
        this.module = orionPamDPayFragmentProviderModule;
        this.crashHelperProvider = jVar;
    }

    public static OrionPamDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory create(OrionPamDPayFragmentProviderModule orionPamDPayFragmentProviderModule, j<o> jVar) {
        return new OrionPamDPayFragmentProviderModule_ProvideDPayFragment$orion_pam_payments_releaseFactory(orionPamDPayFragmentProviderModule, jVar);
    }

    public static OrionPamPaymentBtnFragment provideDPayFragment$orion_pam_payments_release(OrionPamDPayFragmentProviderModule orionPamDPayFragmentProviderModule, o oVar) {
        return (OrionPamPaymentBtnFragment) i.e(orionPamDPayFragmentProviderModule.provideDPayFragment$orion_pam_payments_release(oVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentBtnFragment m136get() {
        return provideDPayFragment$orion_pam_payments_release(this.module, (o) this.crashHelperProvider.get());
    }
}
