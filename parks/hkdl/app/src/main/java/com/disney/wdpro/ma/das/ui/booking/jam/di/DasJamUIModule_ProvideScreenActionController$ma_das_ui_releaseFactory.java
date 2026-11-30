package com.disney.wdpro.ma.das.ui.booking.jam.di;

import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenAction;
import com.disney.wdpro.ma.das.ui.navigation.DasNavigationScreenType;
import com.disney.wdpro.ma.das.ui.navigation.DasScreenActionModifier;
import com.disney.wdpro.ma.support.navigation.MAGraphAction;
import com.disney.wdpro.ma.support.navigation.MAGraphActionController;
import com.disney.wdpro.ma.support.navigation.MANavigationFlow;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamUIModule_ProvideScreenActionController$ma_das_ui_releaseFactory implements e<MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>>> {
    private final j<DasJamFragment> fragmentProvider;
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideScreenActionController$ma_das_ui_releaseFactory(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        this.module = dasJamUIModule;
        this.fragmentProvider = jVar;
    }

    public static DasJamUIModule_ProvideScreenActionController$ma_das_ui_releaseFactory create(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        return new DasJamUIModule_ProvideScreenActionController$ma_das_ui_releaseFactory(dasJamUIModule, jVar);
    }

    public static MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> provideScreenActionController$ma_das_ui_release(DasJamUIModule dasJamUIModule, DasJamFragment dasJamFragment) {
        return (MAGraphActionController) i.e(dasJamUIModule.provideScreenActionController$ma_das_ui_release(dasJamFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAGraphActionController<MAGraphAction, DasScreenActionModifier, MANavigationFlow<DasNavigationScreenType, DasNavigationScreenAction>> m74get() {
        return provideScreenActionController$ma_das_ui_release(this.module, (DasJamFragment) this.fragmentProvider.get());
    }
}
