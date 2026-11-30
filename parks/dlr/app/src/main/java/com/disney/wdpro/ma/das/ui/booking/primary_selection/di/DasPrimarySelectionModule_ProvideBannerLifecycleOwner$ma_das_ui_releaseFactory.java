package com.disney.wdpro.ma.das.ui.booking.primary_selection.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.ui.DasPrimarySelectionFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasPrimarySelectionModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasPrimarySelectionFragment> fragmentProvider;
    private final DasPrimarySelectionModule module;

    private DasPrimarySelectionModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        this.module = dasPrimarySelectionModule;
        this.fragmentProvider = jVar;
    }

    public static DasPrimarySelectionModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasPrimarySelectionModule dasPrimarySelectionModule, j<DasPrimarySelectionFragment> jVar) {
        return new DasPrimarySelectionModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasPrimarySelectionModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasPrimarySelectionModule dasPrimarySelectionModule, DasPrimarySelectionFragment dasPrimarySelectionFragment) {
        return (u) i.e(dasPrimarySelectionModule.provideBannerLifecycleOwner$ma_das_ui_release(dasPrimarySelectionFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m68get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasPrimarySelectionFragment) this.fragmentProvider.get());
    }
}
