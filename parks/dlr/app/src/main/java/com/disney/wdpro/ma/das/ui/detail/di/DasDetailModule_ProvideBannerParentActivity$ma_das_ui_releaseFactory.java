package com.disney.wdpro.ma.das.ui.detail.di;

import androidx.fragment.app.r;
import com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class DasDetailModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory implements e<r> {
    private final j<DasDetailFragment> fragmentProvider;
    private final DasDetailModule module;

    private DasDetailModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(DasDetailModule dasDetailModule, j<DasDetailFragment> jVar) {
        this.module = dasDetailModule;
        this.fragmentProvider = jVar;
    }

    public static DasDetailModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory create(DasDetailModule dasDetailModule, j<DasDetailFragment> jVar) {
        return new DasDetailModule_ProvideBannerParentActivity$ma_das_ui_releaseFactory(dasDetailModule, jVar);
    }

    public static r provideBannerParentActivity$ma_das_ui_release(DasDetailModule dasDetailModule, DasDetailFragment dasDetailFragment) {
        return (r) i.e(dasDetailModule.provideBannerParentActivity$ma_das_ui_release(dasDetailFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m151get() {
        return provideBannerParentActivity$ma_das_ui_release(this.module, (DasDetailFragment) this.fragmentProvider.get());
    }
}
