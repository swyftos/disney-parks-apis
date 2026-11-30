package com.disney.wdpro.ma.detail.ui.detail.di;

import androidx.lifecycle.u;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAParkPassDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory implements e<u> {
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        this.module = mAParkPassDetailsFragmentModule;
    }

    public static MAParkPassDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return new MAParkPassDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule);
    }

    public static u provideBannerLifecycleOwner$ma_detail_ui_release(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return (u) i.e(mAParkPassDetailsFragmentModule.provideBannerLifecycleOwner$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m96get() {
        return provideBannerLifecycleOwner$ma_detail_ui_release(this.module);
    }
}
