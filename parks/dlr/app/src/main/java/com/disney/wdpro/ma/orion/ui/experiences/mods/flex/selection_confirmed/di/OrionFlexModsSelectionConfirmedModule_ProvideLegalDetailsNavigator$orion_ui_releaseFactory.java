package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionFlexModsSelectionConfirmedModule module;

    private OrionFlexModsSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionFlexModsSelectionConfirmedModule;
        this.helperProvider = jVar;
    }

    public static OrionFlexModsSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, j<ScreenNavigationHelper> jVar) {
        return new OrionFlexModsSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionFlexModsSelectionConfirmedModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionFlexModsSelectionConfirmedModule orionFlexModsSelectionConfirmedModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionFlexModsSelectionConfirmedModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m403get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
