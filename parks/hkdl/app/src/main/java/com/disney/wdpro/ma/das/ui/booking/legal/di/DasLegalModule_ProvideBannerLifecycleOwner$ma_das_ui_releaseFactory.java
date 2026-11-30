package com.disney.wdpro.ma.das.ui.booking.legal.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.legal.DasLegalFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasLegalModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasLegalFragment> fragmentProvider;
    private final DasLegalModule module;

    private DasLegalModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasLegalModule dasLegalModule, j<DasLegalFragment> jVar) {
        this.module = dasLegalModule;
        this.fragmentProvider = jVar;
    }

    public static DasLegalModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasLegalModule dasLegalModule, j<DasLegalFragment> jVar) {
        return new DasLegalModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasLegalModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasLegalModule dasLegalModule, DasLegalFragment dasLegalFragment) {
        return (u) i.e(dasLegalModule.provideBannerLifecycleOwner$ma_das_ui_release(dasLegalFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m76get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasLegalFragment) this.fragmentProvider.get());
    }
}
