package com.disney.wdpro.ma.detail.ui.detail.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MANonStandardDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory implements e<u> {
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        this.module = mANonStandardDetailsFragmentModule;
    }

    public static MANonStandardDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return new MANonStandardDetailsFragmentModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule);
    }

    public static u provideBannerLifecycleOwner$ma_detail_ui_release(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return (u) i.e(mANonStandardDetailsFragmentModule.provideBannerLifecycleOwner$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m85get() {
        return provideBannerLifecycleOwner$ma_detail_ui_release(this.module);
    }
}
