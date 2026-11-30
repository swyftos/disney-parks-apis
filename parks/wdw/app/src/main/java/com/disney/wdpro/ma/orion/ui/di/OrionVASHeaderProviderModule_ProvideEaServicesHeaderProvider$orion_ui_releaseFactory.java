package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.services.di.MAHeaderProvider;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionVASHeaderProviderModule_ProvideEaServicesHeaderProvider$orion_ui_releaseFactory implements jm0.e<MAHeaderProvider> {
    private final OrionVASHeaderProviderModule module;
    private final jm0.j<MAHeaderProvider> serviceHeaderProvider;

    private OrionVASHeaderProviderModule_ProvideEaServicesHeaderProvider$orion_ui_releaseFactory(OrionVASHeaderProviderModule orionVASHeaderProviderModule, jm0.j<MAHeaderProvider> jVar) {
        this.module = orionVASHeaderProviderModule;
        this.serviceHeaderProvider = jVar;
    }

    public static OrionVASHeaderProviderModule_ProvideEaServicesHeaderProvider$orion_ui_releaseFactory create(OrionVASHeaderProviderModule orionVASHeaderProviderModule, jm0.j<MAHeaderProvider> jVar) {
        return new OrionVASHeaderProviderModule_ProvideEaServicesHeaderProvider$orion_ui_releaseFactory(orionVASHeaderProviderModule, jVar);
    }

    public static MAHeaderProvider provideEaServicesHeaderProvider$orion_ui_release(OrionVASHeaderProviderModule orionVASHeaderProviderModule, MAHeaderProvider mAHeaderProvider) {
        return (MAHeaderProvider) jm0.i.e(orionVASHeaderProviderModule.provideEaServicesHeaderProvider$orion_ui_release(mAHeaderProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m219get() {
        return provideEaServicesHeaderProvider$orion_ui_release(this.module, (MAHeaderProvider) this.serviceHeaderProvider.get());
    }
}
