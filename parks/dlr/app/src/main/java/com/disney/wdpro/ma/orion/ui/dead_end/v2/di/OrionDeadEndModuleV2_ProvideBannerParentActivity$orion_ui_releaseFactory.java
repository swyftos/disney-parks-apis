package com.disney.wdpro.ma.orion.ui.dead_end.v2.di;

import androidx.fragment.app.r;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeadEndModuleV2_ProvideBannerParentActivity$orion_ui_releaseFactory implements e<r> {
    private final OrionDeadEndModuleV2 module;

    private OrionDeadEndModuleV2_ProvideBannerParentActivity$orion_ui_releaseFactory(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        this.module = orionDeadEndModuleV2;
    }

    public static OrionDeadEndModuleV2_ProvideBannerParentActivity$orion_ui_releaseFactory create(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return new OrionDeadEndModuleV2_ProvideBannerParentActivity$orion_ui_releaseFactory(orionDeadEndModuleV2);
    }

    public static r provideBannerParentActivity$orion_ui_release(OrionDeadEndModuleV2 orionDeadEndModuleV2) {
        return (r) i.e(orionDeadEndModuleV2.provideBannerParentActivity$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public r m189get() {
        return provideBannerParentActivity$orion_ui_release(this.module);
    }
}
