package com.disney.wdpro.ma.detail.ui.cancel.choose_party.di;

import androidx.lifecycle.u;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MACancelPartyModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory implements e<u> {
    private final MACancelPartyModule module;

    private MACancelPartyModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(MACancelPartyModule mACancelPartyModule) {
        this.module = mACancelPartyModule;
    }

    public static MACancelPartyModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory create(MACancelPartyModule mACancelPartyModule) {
        return new MACancelPartyModule_ProvideBannerLifecycleOwner$ma_detail_ui_releaseFactory(mACancelPartyModule);
    }

    public static u provideBannerLifecycleOwner$ma_detail_ui_release(MACancelPartyModule mACancelPartyModule) {
        return (u) i.e(mACancelPartyModule.provideBannerLifecycleOwner$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public u m38get() {
        return provideBannerLifecycleOwner$ma_detail_ui_release(this.module);
    }
}
