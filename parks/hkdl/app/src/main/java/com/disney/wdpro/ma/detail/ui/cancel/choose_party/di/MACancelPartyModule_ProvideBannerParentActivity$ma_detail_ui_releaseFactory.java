package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import androidx.fragment.app.r;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory implements e<r> {
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(MACancelPartyModule mACancelPartyModule) {
        this.module = mACancelPartyModule;
    }

    public static MACancelPartyModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory create(MACancelPartyModule mACancelPartyModule) {
        return new MACancelPartyModule_ProvideBannerParentActivity$ma_detail_ui_releaseFactory(mACancelPartyModule);
    }

    public static r provideBannerParentActivity$ma_detail_ui_release(MACancelPartyModule mACancelPartyModule) {
        return (r) i.e(mACancelPartyModule.provideBannerParentActivity$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m39get() {
        return provideBannerParentActivity$ma_detail_ui_release(this.module);
    }
}
