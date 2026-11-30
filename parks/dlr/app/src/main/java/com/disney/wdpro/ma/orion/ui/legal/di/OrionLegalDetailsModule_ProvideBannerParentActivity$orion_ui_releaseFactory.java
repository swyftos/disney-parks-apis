package com.disney.wdpro.ma.orion.ui.legal.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionLegalDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionLegalDetailsModule module;

    private OrionLegalDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionLegalDetailsModule orionLegalDetailsModule) {
        this.module = orionLegalDetailsModule;
    }

    public static OrionLegalDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionLegalDetailsModule orionLegalDetailsModule) {
        return new OrionLegalDetailsModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionLegalDetailsModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionLegalDetailsModule orionLegalDetailsModule) {
        return (r) i.e(orionLegalDetailsModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m462get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
