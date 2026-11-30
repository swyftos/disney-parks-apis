package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamCardOnFileMapper;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory.OrionPamOneClickScreenStateFactoryProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_pam_payments_releaseFactory implements e<OrionPamOneClickScreenStateFactoryProvider> {
    private final OrionPamOneClickPaymentFragmentModule module;
    private final j<OrionPamCardOnFileMapper> orionPamCardOnFileMapperProvider;

    private OrionPamOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<OrionPamCardOnFileMapper> jVar) {
        this.module = orionPamOneClickPaymentFragmentModule;
        this.orionPamCardOnFileMapperProvider = jVar;
    }

    public static OrionPamOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, j<OrionPamCardOnFileMapper> jVar) {
        return new OrionPamOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_pam_payments_releaseFactory(orionPamOneClickPaymentFragmentModule, jVar);
    }

    public static OrionPamOneClickScreenStateFactoryProvider provideScreenStateFactoryProvider$orion_pam_payments_release(OrionPamOneClickPaymentFragmentModule orionPamOneClickPaymentFragmentModule, OrionPamCardOnFileMapper orionPamCardOnFileMapper) {
        return (OrionPamOneClickScreenStateFactoryProvider) i.e(orionPamOneClickPaymentFragmentModule.provideScreenStateFactoryProvider$orion_pam_payments_release(orionPamCardOnFileMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamOneClickScreenStateFactoryProvider m163get() {
        return provideScreenStateFactoryProvider$orion_pam_payments_release(this.module, (OrionPamCardOnFileMapper) this.orionPamCardOnFileMapperProvider.get());
    }
}
