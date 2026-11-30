package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvidesNavigationProvider$orion_ui_releaseFactory implements e<ScreenNavigationHelper> {
    private final OrionHubModule module;

    private OrionHubModule_ProvidesNavigationProvider$orion_ui_releaseFactory(OrionHubModule orionHubModule) {
        this.module = orionHubModule;
    }

    public static OrionHubModule_ProvidesNavigationProvider$orion_ui_releaseFactory create(OrionHubModule orionHubModule) {
        return new OrionHubModule_ProvidesNavigationProvider$orion_ui_releaseFactory(orionHubModule);
    }

    public static ScreenNavigationHelper providesNavigationProvider$orion_ui_release(OrionHubModule orionHubModule) {
        return (ScreenNavigationHelper) i.e(orionHubModule.providesNavigationProvider$orion_ui_release());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ScreenNavigationHelper m439get() {
        return providesNavigationProvider$orion_ui_release(this.module);
    }
}
