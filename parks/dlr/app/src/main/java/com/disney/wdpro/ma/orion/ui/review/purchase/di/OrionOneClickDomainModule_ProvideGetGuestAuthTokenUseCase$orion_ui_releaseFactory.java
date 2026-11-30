package com.disney.wdpro.ma.orion.ui.review.purchase.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<f> authenticationManagerProvider;
    private final OrionOneClickDomainModule module;

    private OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(OrionOneClickDomainModule orionOneClickDomainModule, j<f> jVar) {
        this.module = orionOneClickDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory create(OrionOneClickDomainModule orionOneClickDomainModule, j<f> jVar) {
        return new OrionOneClickDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(orionOneClickDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_ui_release(OrionOneClickDomainModule orionOneClickDomainModule, f fVar) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionOneClickDomainModule.provideGetGuestAuthTokenUseCase$orion_ui_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m845get() {
        return provideGetGuestAuthTokenUseCase$orion_ui_release(this.module, (f) this.authenticationManagerProvider.get());
    }
}
