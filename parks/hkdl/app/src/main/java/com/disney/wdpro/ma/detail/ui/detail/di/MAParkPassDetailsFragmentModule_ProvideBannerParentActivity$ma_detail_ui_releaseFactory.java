package com.disney.wdpro.ma.detail.ui.detail.di;

import androidx.fragment.app.r;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory implements e<r> {
    private final MAParkPassDetailsFragmentModule module;

    private MAParkPassDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        this.module = mAParkPassDetailsFragmentModule;
    }

    public static MAParkPassDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory create(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return new MAParkPassDetailsFragmentModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(mAParkPassDetailsFragmentModule);
    }

    public static r provideBannerParentActivity$ma_detail_ui_release(MAParkPassDetailsFragmentModule mAParkPassDetailsFragmentModule) {
        return (r) i.e(mAParkPassDetailsFragmentModule.provideBannerParentActivity$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m97get() {
        return provideBannerParentActivity$ma_detail_ui_release(this.module);
    }
}
