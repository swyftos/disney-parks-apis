package com.disney.wdpro.ma.orion.ui.purchase.individual.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyScreenNavigator;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectionActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory implements e<OrionChangePartyScreenNavigator> {
    private final j<ScreenNavigationHelper> helperProvider;
    private final OrionSelectionActivityModule module;

    private OrionSelectionActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(OrionSelectionActivityModule orionSelectionActivityModule, j<ScreenNavigationHelper> jVar) {
        this.module = orionSelectionActivityModule;
        this.helperProvider = jVar;
    }

    public static OrionSelectionActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory create(OrionSelectionActivityModule orionSelectionActivityModule, j<ScreenNavigationHelper> jVar) {
        return new OrionSelectionActivityModule_ProvideOrionChangePartyScreenNavigator$orion_ui_releaseFactory(orionSelectionActivityModule, jVar);
    }

    public static OrionChangePartyScreenNavigator provideOrionChangePartyScreenNavigator$orion_ui_release(OrionSelectionActivityModule orionSelectionActivityModule, ScreenNavigationHelper screenNavigationHelper) {
        return (OrionChangePartyScreenNavigator) i.e(orionSelectionActivityModule.provideOrionChangePartyScreenNavigator$orion_ui_release(screenNavigationHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionChangePartyScreenNavigator m777get() {
        return provideOrionChangePartyScreenNavigator$orion_ui_release(this.module, (ScreenNavigationHelper) this.helperProvider.get());
    }
}
