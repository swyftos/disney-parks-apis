package com.disney.wdpro.ma.orion.ui.select_time.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionSelectATimeModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionSelectATimeModule module;

    private OrionSelectATimeModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionSelectATimeModule orionSelectATimeModule) {
        this.module = orionSelectATimeModule;
    }

    public static OrionSelectATimeModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionSelectATimeModule orionSelectATimeModule) {
        return new OrionSelectATimeModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionSelectATimeModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionSelectATimeModule orionSelectATimeModule) {
        return (r) i.e(orionSelectATimeModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m944get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
