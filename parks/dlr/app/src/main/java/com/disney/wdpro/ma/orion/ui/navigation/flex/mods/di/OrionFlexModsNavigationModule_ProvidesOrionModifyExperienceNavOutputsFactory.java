package com.disney.wdpro.ma.orion.ui.navigation.flex.mods.di;

import android.content.Context;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory implements e<OrionFlexModsModifyExperienceNavOutputs> {
    private final j<Context> contextProvider;
    private final j<OrionInternalDeepLinks> internalDeepLinksProvider;
    private final OrionFlexModsNavigationModule module;
    private final j<ScreenNavigationHelper> screenNavigationHelperProvider;

    private OrionFlexModsNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory(OrionFlexModsNavigationModule orionFlexModsNavigationModule, j<Context> jVar, j<ScreenNavigationHelper> jVar2, j<OrionInternalDeepLinks> jVar3) {
        this.module = orionFlexModsNavigationModule;
        this.contextProvider = jVar;
        this.screenNavigationHelperProvider = jVar2;
        this.internalDeepLinksProvider = jVar3;
    }

    public static OrionFlexModsNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory create(OrionFlexModsNavigationModule orionFlexModsNavigationModule, j<Context> jVar, j<ScreenNavigationHelper> jVar2, j<OrionInternalDeepLinks> jVar3) {
        return new OrionFlexModsNavigationModule_ProvidesOrionModifyExperienceNavOutputsFactory(orionFlexModsNavigationModule, jVar, jVar2, jVar3);
    }

    public static OrionFlexModsModifyExperienceNavOutputs providesOrionModifyExperienceNavOutputs(OrionFlexModsNavigationModule orionFlexModsNavigationModule, Context context, ScreenNavigationHelper screenNavigationHelper, OrionInternalDeepLinks orionInternalDeepLinks) {
        return (OrionFlexModsModifyExperienceNavOutputs) i.e(orionFlexModsNavigationModule.providesOrionModifyExperienceNavOutputs(context, screenNavigationHelper, orionInternalDeepLinks));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceNavOutputs m480get() {
        return providesOrionModifyExperienceNavOutputs(this.module, (Context) this.contextProvider.get(), (ScreenNavigationHelper) this.screenNavigationHelperProvider.get(), (OrionInternalDeepLinks) this.internalDeepLinksProvider.get());
    }
}
