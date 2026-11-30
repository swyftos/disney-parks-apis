package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionOneClickDomainModule module;

    private OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(OrionOneClickDomainModule orionOneClickDomainModule, j<AuthenticationManager> jVar) {
        this.module = orionOneClickDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory create(OrionOneClickDomainModule orionOneClickDomainModule, j<AuthenticationManager> jVar) {
        return new OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(orionOneClickDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_ui_release(OrionOneClickDomainModule orionOneClickDomainModule, AuthenticationManager authenticationManager) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionOneClickDomainModule.provideGetGuestAuthTokenUseCase$orion_ui_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m845get() {
        return provideGetGuestAuthTokenUseCase$orion_ui_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
