package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionUiModule_ProvideTipBoardServicesHeaderProvider$orion_ui_releaseFactory implements jm0.e<MAHeaderProvider> {
    private final OrionUiModule module;
    private final jm0.j<MAHeaderProvider> serviceHeaderProvider;

    private OrionUiModule_ProvideTipBoardServicesHeaderProvider$orion_ui_releaseFactory(OrionUiModule orionUiModule, jm0.j<MAHeaderProvider> jVar) {
        this.module = orionUiModule;
        this.serviceHeaderProvider = jVar;
    }

    public static OrionUiModule_ProvideTipBoardServicesHeaderProvider$orion_ui_releaseFactory create(OrionUiModule orionUiModule, jm0.j<MAHeaderProvider> jVar) {
        return new OrionUiModule_ProvideTipBoardServicesHeaderProvider$orion_ui_releaseFactory(orionUiModule, jVar);
    }

    public static MAHeaderProvider provideTipBoardServicesHeaderProvider$orion_ui_release(OrionUiModule orionUiModule, MAHeaderProvider mAHeaderProvider) {
        return (MAHeaderProvider) jm0.i.e(orionUiModule.provideTipBoardServicesHeaderProvider$orion_ui_release(mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m218get() {
        return provideTipBoardServicesHeaderProvider$orion_ui_release(this.module, (MAHeaderProvider) this.serviceHeaderProvider.get());
    }
}
