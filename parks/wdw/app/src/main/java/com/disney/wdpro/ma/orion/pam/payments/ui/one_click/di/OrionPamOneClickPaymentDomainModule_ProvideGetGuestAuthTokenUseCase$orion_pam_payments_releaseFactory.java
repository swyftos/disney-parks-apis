package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionPamOneClickPaymentDomainModule module;

    private OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<AuthenticationManager> jVar) {
        this.module = orionPamOneClickPaymentDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory create(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, j<AuthenticationManager> jVar) {
        return new OrionPamOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_pam_payments_releaseFactory(orionPamOneClickPaymentDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_pam_payments_release(OrionPamOneClickPaymentDomainModule orionPamOneClickPaymentDomainModule, AuthenticationManager authenticationManager) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionPamOneClickPaymentDomainModule.provideGetGuestAuthTokenUseCase$orion_pam_payments_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m152get() {
        return provideGetGuestAuthTokenUseCase$orion_pam_payments_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
