package com.disney.wdpro.ma.das.ui.detail.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes7.dex */
public final class DasDetailModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasDetailFragment> fragmentProvider;
    private final DasDetailModule module;

    private DasDetailModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasDetailModule dasDetailModule, j<DasDetailFragment> jVar) {
        this.module = dasDetailModule;
        this.fragmentProvider = jVar;
    }

    public static DasDetailModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasDetailModule dasDetailModule, j<DasDetailFragment> jVar) {
        return new DasDetailModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasDetailModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasDetailModule dasDetailModule, DasDetailFragment dasDetailFragment) {
        return (u) i.e(dasDetailModule.provideBannerLifecycleOwner$ma_das_ui_release(dasDetailFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m150get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasDetailFragment) this.fragmentProvider.get());
    }
}
