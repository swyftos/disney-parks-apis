package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAReplacementOptionsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory implements e<u> {
    private final MAReplacementOptionsFragmentModule module;

    private MAReplacementOptionsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        this.module = mAReplacementOptionsFragmentModule;
    }

    public static MAReplacementOptionsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        return new MAReplacementOptionsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(mAReplacementOptionsFragmentModule);
    }

    public static u provideBannerLifecycleOwner$ma_detail_ui_release(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        return (u) i.e(mAReplacementOptionsFragmentModule.provideBannerLifecycleOwner$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m125get() {
        return provideBannerLifecycleOwner$ma_detail_ui_release(this.module);
    }
}
