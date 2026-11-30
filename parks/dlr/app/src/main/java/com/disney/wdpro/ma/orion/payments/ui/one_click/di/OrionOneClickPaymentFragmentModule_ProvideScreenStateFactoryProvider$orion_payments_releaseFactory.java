package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.CardOnFileMapper;
import com.disney.wdpro.ma.orion.payments.ui.one_click.factory.OrionOneClickScreenStateFactoryProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_payments_releaseFactory implements e<OrionOneClickScreenStateFactoryProvider> {
    private final j<CardOnFileMapper> cardOnFileMapperProvider;
    private final OrionOneClickPaymentFragmentModule module;

    private OrionOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_payments_releaseFactory(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<CardOnFileMapper> jVar) {
        this.module = orionOneClickPaymentFragmentModule;
        this.cardOnFileMapperProvider = jVar;
    }

    public static OrionOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_payments_releaseFactory create(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, j<CardOnFileMapper> jVar) {
        return new OrionOneClickPaymentFragmentModule_ProvideScreenStateFactoryProvider$orion_payments_releaseFactory(orionOneClickPaymentFragmentModule, jVar);
    }

    public static OrionOneClickScreenStateFactoryProvider provideScreenStateFactoryProvider$orion_payments_release(OrionOneClickPaymentFragmentModule orionOneClickPaymentFragmentModule, CardOnFileMapper cardOnFileMapper) {
        return (OrionOneClickScreenStateFactoryProvider) i.e(orionOneClickPaymentFragmentModule.provideScreenStateFactoryProvider$orion_payments_release(cardOnFileMapper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionOneClickScreenStateFactoryProvider m41get() {
        return provideScreenStateFactoryProvider$orion_payments_release(this.module, (CardOnFileMapper) this.cardOnFileMapperProvider.get());
    }
}
