package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di;

import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionNavigationMachineProviderFactory implements e<OrionFlexModsReviewAndConfirmNavigationMachineProvider> {
    private final OrionFlexModsReviewAndConfirmNavigationModule module;

    private OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionNavigationMachineProviderFactory(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule) {
        this.module = orionFlexModsReviewAndConfirmNavigationModule;
    }

    public static OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionNavigationMachineProviderFactory create(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule) {
        return new OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionNavigationMachineProviderFactory(orionFlexModsReviewAndConfirmNavigationModule);
    }

    public static OrionFlexModsReviewAndConfirmNavigationMachineProvider providesOrionNavigationMachineProvider(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule) {
        return (OrionFlexModsReviewAndConfirmNavigationMachineProvider) i.e(orionFlexModsReviewAndConfirmNavigationModule.providesOrionNavigationMachineProvider());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewAndConfirmNavigationMachineProvider m483get() {
        return providesOrionNavigationMachineProvider(this.module);
    }
}
