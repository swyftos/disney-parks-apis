package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<f> authenticationManagerProvider;
    private final OrionReviewSelectionDomainModule module;

    private OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<f> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<f> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, f fVar) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionReviewSelectionDomainModule.provideGetGuestAuthTokenUseCase$orion_ui_release(fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m895get() {
        return provideGetGuestAuthTokenUseCase$orion_ui_release(this.module, (f) this.authenticationManagerProvider.get());
    }
}
