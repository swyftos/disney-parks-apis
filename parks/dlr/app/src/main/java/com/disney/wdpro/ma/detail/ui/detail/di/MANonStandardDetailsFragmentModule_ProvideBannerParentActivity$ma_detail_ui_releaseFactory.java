package com.disney.wdpro.ma.detail.ui.detail.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MANonStandardDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory implements e<r> {
    private final MANonStandardDetailsFragmentModule module;

    private MANonStandardDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        this.module = mANonStandardDetailsFragmentModule;
    }

    public static MANonStandardDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory create(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return new MANonStandardDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(mANonStandardDetailsFragmentModule);
    }

    public static r provideBannerParentActivity$ma_detail_ui_release(MANonStandardDetailsFragmentModule mANonStandardDetailsFragmentModule) {
        return (r) i.e(mANonStandardDetailsFragmentModule.provideBannerParentActivity$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m86get() {
        return provideBannerParentActivity$ma_detail_ui_release(this.module);
    }
}
