package com.disney.wdpro.ma.das.ui.booking.jam.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.booking.jam.DasJamFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasJamUIModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasJamFragment> fragmentProvider;
    private final DasJamUIModule module;

    private DasJamUIModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        this.module = dasJamUIModule;
        this.fragmentProvider = jVar;
    }

    public static DasJamUIModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasJamUIModule dasJamUIModule, j<DasJamFragment> jVar) {
        return new DasJamUIModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasJamUIModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasJamUIModule dasJamUIModule, DasJamFragment dasJamFragment) {
        return (u) i.e(dasJamUIModule.provideBannerLifecycleOwner$ma_das_ui_release(dasJamFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m68get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasJamFragment) this.fragmentProvider.get());
    }
}
