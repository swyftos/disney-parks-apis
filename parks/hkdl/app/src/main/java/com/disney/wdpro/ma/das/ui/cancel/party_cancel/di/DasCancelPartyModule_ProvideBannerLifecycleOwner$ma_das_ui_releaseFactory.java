package com.disney.wdpro.ma.das.ui.cancel.party_cancel.di;

import androidx.lifecycle.u;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.ui.DasCancelPartyFragment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasCancelPartyModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory implements e<u> {
    private final j<DasCancelPartyFragment> fragmentProvider;
    private final DasCancelPartyModule module;

    private DasCancelPartyModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(DasCancelPartyModule dasCancelPartyModule, j<DasCancelPartyFragment> jVar) {
        this.module = dasCancelPartyModule;
        this.fragmentProvider = jVar;
    }

    public static DasCancelPartyModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory create(DasCancelPartyModule dasCancelPartyModule, j<DasCancelPartyFragment> jVar) {
        return new DasCancelPartyModule_ProvideBannerLifecycleOwner$ma_das_ui_releaseFactory(dasCancelPartyModule, jVar);
    }

    public static u provideBannerLifecycleOwner$ma_das_ui_release(DasCancelPartyModule dasCancelPartyModule, DasCancelPartyFragment dasCancelPartyFragment) {
        return (u) i.e(dasCancelPartyModule.provideBannerLifecycleOwner$ma_das_ui_release(dasCancelPartyFragment));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m138get() {
        return provideBannerLifecycleOwner$ma_das_ui_release(this.module, (DasCancelPartyFragment) this.fragmentProvider.get());
    }
}
