package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.di;

import com.disney.wdpro.ma.orion.ui.party.confirm.v1.factories.screen.OrionUnableToDisplayScreenFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewDetailsModule_ProvideOrionUnableToDisplayScreenFactoryFactory implements e<OrionUnableToDisplayScreenFactory> {
    private final OrionFlexModsReviewDetailsModule module;

    private OrionFlexModsReviewDetailsModule_ProvideOrionUnableToDisplayScreenFactoryFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        this.module = orionFlexModsReviewDetailsModule;
    }

    public static OrionFlexModsReviewDetailsModule_ProvideOrionUnableToDisplayScreenFactoryFactory create(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return new OrionFlexModsReviewDetailsModule_ProvideOrionUnableToDisplayScreenFactoryFactory(orionFlexModsReviewDetailsModule);
    }

    public static OrionUnableToDisplayScreenFactory provideOrionUnableToDisplayScreenFactory(OrionFlexModsReviewDetailsModule orionFlexModsReviewDetailsModule) {
        return (OrionUnableToDisplayScreenFactory) i.e(orionFlexModsReviewDetailsModule.provideOrionUnableToDisplayScreenFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionUnableToDisplayScreenFactory m388get() {
        return provideOrionUnableToDisplayScreenFactory(this.module);
    }
}
