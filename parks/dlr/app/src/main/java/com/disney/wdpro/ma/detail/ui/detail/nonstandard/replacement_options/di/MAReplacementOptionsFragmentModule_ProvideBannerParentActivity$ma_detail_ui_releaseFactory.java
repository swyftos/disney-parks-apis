package com.disney.wdpro.ma.detail.ui.detail.nonstandard.replacement_options.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MAReplacementOptionsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory implements e<r> {
    private final MAReplacementOptionsFragmentModule module;

    private MAReplacementOptionsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        this.module = mAReplacementOptionsFragmentModule;
    }

    public static MAReplacementOptionsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory create(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        return new MAReplacementOptionsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(mAReplacementOptionsFragmentModule);
    }

    public static r provideBannerParentActivity$ma_detail_ui_release(MAReplacementOptionsFragmentModule mAReplacementOptionsFragmentModule) {
        return (r) i.e(mAReplacementOptionsFragmentModule.provideBannerParentActivity$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m126get() {
        return provideBannerParentActivity$ma_detail_ui_release(this.module);
    }
}
