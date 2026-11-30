package com.disney.wdpro.ma.orion.ui.confirm.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.legal.navigation.OrionLegalDetailsScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory implements e<OrionLegalDetailsScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionSelectionConfirmedModule module;

    private OrionSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(OrionSelectionConfirmedModule orionSelectionConfirmedModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionSelectionConfirmedModule;
        this.helperProvider = jVar;
    }

    public static OrionSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory create(OrionSelectionConfirmedModule orionSelectionConfirmedModule, j<ScreenNavigationHelper> jVar) {
        return new OrionSelectionConfirmedModule_ProvideLegalDetailsNavigator$orion_ui_releaseFactory(orionSelectionConfirmedModule, jVar);
    }

    public static OrionLegalDetailsScreenNavigator provideLegalDetailsNavigator$orion_ui_release(OrionSelectionConfirmedModule orionSelectionConfirmedModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionLegalDetailsScreenNavigator) i.e(orionSelectionConfirmedModule.provideLegalDetailsNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionLegalDetailsScreenNavigator m64get() {
        return provideLegalDetailsNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
