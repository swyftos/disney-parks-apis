package com.disney.wdpro.ma.das.ui.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasUiModule_ProvideDasDestination$ma_das_ui_releaseFactory implements e<DasDestination> {
    private final DasUiModule module;
    private final j<n> parkAppConfigurationProvider;

    private DasUiModule_ProvideDasDestination$ma_das_ui_releaseFactory(DasUiModule dasUiModule, j<n> jVar) {
        this.module = dasUiModule;
        this.parkAppConfigurationProvider = jVar;
    }

    public static DasUiModule_ProvideDasDestination$ma_das_ui_releaseFactory create(DasUiModule dasUiModule, j<n> jVar) {
        return new DasUiModule_ProvideDasDestination$ma_das_ui_releaseFactory(dasUiModule, jVar);
    }

    public static DasDestination provideDasDestination$ma_das_ui_release(DasUiModule dasUiModule, n nVar) {
        return (DasDestination) i.e(dasUiModule.provideDasDestination$ma_das_ui_release(nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDestination m217get() {
        return provideDasDestination$ma_das_ui_release(this.module, (n) this.parkAppConfigurationProvider.get());
    }
}
