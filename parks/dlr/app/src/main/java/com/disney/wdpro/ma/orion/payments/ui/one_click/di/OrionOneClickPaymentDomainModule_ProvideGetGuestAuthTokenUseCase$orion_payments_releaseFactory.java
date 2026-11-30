package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<f> authenticationManagerProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<f> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<f> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, f fVar) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionOneClickPaymentDomainModule.provideGetGuestAuthTokenUseCase$orion_payments_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m30get() {
        return provideGetGuestAuthTokenUseCase$orion_payments_release(this.module, (f) this.authenticationManagerProvider.get());
    }
}
