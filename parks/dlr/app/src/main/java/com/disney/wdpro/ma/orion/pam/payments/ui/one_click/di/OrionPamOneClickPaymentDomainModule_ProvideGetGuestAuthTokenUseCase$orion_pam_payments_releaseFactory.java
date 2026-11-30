package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<f> authenticationManagerProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<f> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<f> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, f fVar) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionPamOneClickPaymentDomainModule.provideGetGuestAuthTokenUseCase$orion_pam_payments_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m152get() {
        return provideGetGuestAuthTokenUseCase$orion_pam_payments_release(this.module, (f) this.authenticationManagerProvider.get());
    }
}
