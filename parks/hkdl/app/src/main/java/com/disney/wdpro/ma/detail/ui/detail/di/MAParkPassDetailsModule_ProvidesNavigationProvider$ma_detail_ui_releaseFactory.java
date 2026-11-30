package com.disney.wdpro.ma.detail.ui.detail.di;

import com.disney.wdpro.ma.detail.ui.common.ScreenNavigationHelper;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class MAParkPassDetailsModule_ProvidesNavigationProvider$ma_detail_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final MAParkPassDetailsModule module;

    private MAParkPassDetailsModule_ProvidesNavigationProvider$ma_detail_ui_releaseFactory(MAParkPassDetailsModule mAParkPassDetailsModule) {
        this.module = mAParkPassDetailsModule;
    }

    public static MAParkPassDetailsModule_ProvidesNavigationProvider$ma_detail_ui_releaseFactory create(MAParkPassDetailsModule mAParkPassDetailsModule) {
        return new MAParkPassDetailsModule_ProvidesNavigationProvider$ma_detail_ui_releaseFactory(mAParkPassDetailsModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$ma_detail_ui_release(MAParkPassDetailsModule mAParkPassDetailsModule) {
        return (ScreenNavigationHelper) i.e(mAParkPassDetailsModule.providesNavigationProvider$ma_detail_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m104get() {
        return providesNavigationProvider$ma_detail_ui_release(this.module);
    }
}
