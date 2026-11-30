package com.disney.wdpro.ma.orion.payments.ui.one_click.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes11.dex */
public final class OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionOneClickPaymentDomainModule module;

    private OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<AuthenticationManager> jVar) {
        this.module = orionOneClickPaymentDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory create(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, j<AuthenticationManager> jVar) {
        return new OrionOneClickPaymentDomainModule_ProvideGetGuestAuthTokenUseCase$orion_payments_releaseFactory(orionOneClickPaymentDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_payments_release(OrionOneClickPaymentDomainModule orionOneClickPaymentDomainModule, AuthenticationManager authenticationManager) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionOneClickPaymentDomainModule.provideGetGuestAuthTokenUseCase$orion_payments_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m30get() {
        return provideGetGuestAuthTokenUseCase$orion_payments_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
