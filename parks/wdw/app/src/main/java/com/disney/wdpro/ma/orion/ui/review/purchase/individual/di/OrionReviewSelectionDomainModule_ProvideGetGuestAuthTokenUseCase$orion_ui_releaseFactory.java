package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.domain.usecases.OrionPaymentGetGuestAuthTokenUseCase;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory implements e<OrionPaymentGetGuestAuthTokenUseCase> {
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final OrionReviewSelectionDomainModule module;

    private OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<AuthenticationManager> jVar) {
        this.module = orionReviewSelectionDomainModule;
        this.authenticationManagerProvider = jVar;
    }

    public static OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory create(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, j<AuthenticationManager> jVar) {
        return new OrionReviewSelectionDomainModule_ProvideGetGuestAuthTokenUseCase$orion_ui_releaseFactory(orionReviewSelectionDomainModule, jVar);
    }

    public static OrionPaymentGetGuestAuthTokenUseCase provideGetGuestAuthTokenUseCase$orion_ui_release(OrionReviewSelectionDomainModule orionReviewSelectionDomainModule, AuthenticationManager authenticationManager) {
        return (OrionPaymentGetGuestAuthTokenUseCase) i.e(orionReviewSelectionDomainModule.provideGetGuestAuthTokenUseCase$orion_ui_release(authenticationManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentGetGuestAuthTokenUseCase m895get() {
        return provideGetGuestAuthTokenUseCase$orion_ui_release(this.module, (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
