package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasPrimarySelectionModule_ProvideCallingClass$ma_das_ui_releaseFactory implements e<String> {
    private final j<DasPrimarySelectionFragment> fragmentProvider;
    private final DasPrimarySelectionModule module;

    private DasPrimarySelectionModule_ProvideCallingClass$ma_das_ui_releaseFactory(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        this.module = dasPrimarySelectionModule;
        this.fragmentProvider = jVar;
    }

    public static DasPrimarySelectionModule_ProvideCallingClass$ma_das_ui_releaseFactory create(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        return new DasPrimarySelectionModule_ProvideCallingClass$ma_das_ui_releaseFactory(dasPrimarySelectionModule, jVar);
    }

    public static String provideCallingClass$ma_das_ui_release(DasPrimarySelectionModule dasPrimarySelectionModule, DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        return (String) i.e(dasPrimarySelectionModule.provideCallingClass$ma_das_ui_release(dasPrimarySelectionFragment));
    }

    public String get() {
        return provideCallingClass$ma_das_ui_release(this.module, (DasPrimarySelectionFragment) this.fragmentProvider.get());
    }
}
