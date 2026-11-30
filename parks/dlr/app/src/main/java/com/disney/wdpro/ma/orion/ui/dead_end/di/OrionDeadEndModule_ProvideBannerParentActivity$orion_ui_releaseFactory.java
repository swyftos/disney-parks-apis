package com.disney.wdpro.ma.orion.ui.dead_end.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModule_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionDeadEndModule module;

    private OrionDeadEndModule_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionDeadEndModule orionDeadEndModule) {
        this.module = orionDeadEndModule;
    }

    public static OrionDeadEndModule_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionDeadEndModule orionDeadEndModule) {
        return new OrionDeadEndModule_ProvideBannerParentActivity$orion_ui_releaseFactory(orionDeadEndModule);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionDeadEndModule orionDeadEndModule) {
        return (r) i.e(orionDeadEndModule.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m184get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
