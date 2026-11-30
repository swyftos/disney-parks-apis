package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.domain.usecases.OrionDeleteFlexModsOfferUseCase;
import com.disney.wdpro.ma.orion.domain.usecases.OrionDeleteFlexModsOfferUseCaseImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsUseCaseModule_ProvideOrionDeleteFlexModsOfferUseCase$orion_ui_releaseFactory implements e<OrionDeleteFlexModsOfferUseCase> {
    private final j<OrionDeleteFlexModsOfferUseCaseImpl> implProvider;
    private final OrionFlexModsReviewDetailsUseCaseModule module;

    private OrionFlexModsReviewDetailsUseCaseModule_ProvideOrionDeleteFlexModsOfferUseCase$orion_ui_releaseFactory(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, j<OrionDeleteFlexModsOfferUseCaseImpl> jVar) {
        this.module = orionFlexModsReviewDetailsUseCaseModule;
        this.implProvider = jVar;
    }

    public static OrionFlexModsReviewDetailsUseCaseModule_ProvideOrionDeleteFlexModsOfferUseCase$orion_ui_releaseFactory create(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, j<OrionDeleteFlexModsOfferUseCaseImpl> jVar) {
        return new OrionFlexModsReviewDetailsUseCaseModule_ProvideOrionDeleteFlexModsOfferUseCase$orion_ui_releaseFactory(orionFlexModsReviewDetailsUseCaseModule, jVar);
    }

    public static OrionDeleteFlexModsOfferUseCase provideOrionDeleteFlexModsOfferUseCase$orion_ui_release(OrionFlexModsReviewDetailsUseCaseModule orionFlexModsReviewDetailsUseCaseModule, OrionDeleteFlexModsOfferUseCaseImpl orionDeleteFlexModsOfferUseCaseImpl) {
        return (OrionDeleteFlexModsOfferUseCase) i.e(orionFlexModsReviewDetailsUseCaseModule.provideOrionDeleteFlexModsOfferUseCase$orion_ui_release(orionDeleteFlexModsOfferUseCaseImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionDeleteFlexModsOfferUseCase m391get() {
        return provideOrionDeleteFlexModsOfferUseCase$orion_ui_release(this.module, (OrionDeleteFlexModsOfferUseCaseImpl) this.implProvider.get());
    }
}
