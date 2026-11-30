package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamCardOnFileMapper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_pam_payments_releaseFactory implements e<OrionPamCardOnFileMapper> {
    private final OrionPamOneClickPaymentFragmentModule module;

    private OrionPamOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        this.module = orionPamOneClickPaymentFragmentModule;
    }

    public static OrionPamOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return new OrionPamOneClickPaymentFragmentModule_ProvideCardOnFileMapper$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule);
    }

    public static OrionPamCardOnFileMapper provideCardOnFileMapper$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule) {
        return (OrionPamCardOnFileMapper) i.e(orionPamOneClickPaymentFragmentModule.provideCardOnFileMapper$orion_pam_payments_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamCardOnFileMapper m161get() {
        return provideCardOnFileMapper$orion_pam_payments_release(this.module);
    }
}
