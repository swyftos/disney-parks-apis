package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import com.disney.wdpro.ma.das.ui.common.navigation.DasGraphActionControllerWithBackNavigation;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionModule_ProvideScreenActionController$ma_das_ui_releaseFactory implements e<DasGraphActionControllerWithBackNavigation> {
    private final j<DasPrimarySelectionFragment> fragmentProvider;
    private final DasPrimarySelectionModule module;

    private DasPrimarySelectionModule_ProvideScreenActionController$ma_das_ui_releaseFactory(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        this.module = dasPrimarySelectionModule;
        this.fragmentProvider = jVar;
    }

    public static DasPrimarySelectionModule_ProvideScreenActionController$ma_das_ui_releaseFactory create(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        return new DasPrimarySelectionModule_ProvideScreenActionController$ma_das_ui_releaseFactory(dasPrimarySelectionModule, jVar);
    }

    public static DasGraphActionControllerWithBackNavigation provideScreenActionController$ma_das_ui_release(DasPrimarySelectionModule dasPrimarySelectionModule, DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        return (DasGraphActionControllerWithBackNavigation) i.e(dasPrimarySelectionModule.provideScreenActionController$ma_das_ui_release(dasPrimarySelectionFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGraphActionControllerWithBackNavigation m112get() {
        return provideScreenActionController$ma_das_ui_release(this.module, (DasPrimarySelectionFragment) this.fragmentProvider.get());
    }
}
