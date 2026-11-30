package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.di;

import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.navigation.OrionFlexModsReviewAndConfirmNavOutputs;
import com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType;
import com.disney.wdpro.ma.orion.ui.navigation.OrionScreenActionModifier;
import com.disney.wdpro.ma.orion.ui.navigation.flex.mods.review_and_confirm.OrionFlexModsReviewAndConfirmNavigationScreenAction;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory implements e<OrionFlexModsReviewAndConfirmNavOutputs> {
    private final OrionFlexModsReviewAndConfirmNavigationModule module;
    private final j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>>> orionGraphActionControllerProvider;

    private OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>>> jVar) {
        this.module = orionFlexModsReviewAndConfirmNavigationModule;
        this.orionGraphActionControllerProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory create(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule, j<MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>>> jVar) {
        return new OrionFlexModsReviewAndConfirmNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory(orionFlexModsReviewAndConfirmNavigationModule, jVar);
    }

    public static OrionFlexModsReviewAndConfirmNavOutputs providesOrionModifyExperienceNavOutputs(OrionFlexModsReviewAndConfirmNavigationModule orionFlexModsReviewAndConfirmNavigationModule, MAGraphActionController<MAGraphAction, OrionScreenActionModifier, MANavigationFlow<OrionNavigationScreenType, OrionFlexModsReviewAndConfirmNavigationScreenAction>> mAGraphActionController) {
        return (OrionFlexModsReviewAndConfirmNavOutputs) i.e(orionFlexModsReviewAndConfirmNavigationModule.providesOrionModifyExperienceNavOutputs(mAGraphActionController));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsReviewAndConfirmNavOutputs m482get() {
        return providesOrionModifyExperienceNavOutputs(this.module, (MAGraphActionController) this.orionGraphActionControllerProvider.get());
    }
}
