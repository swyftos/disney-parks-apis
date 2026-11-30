package com.disney.hkdlprofile;

import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileServiceProviderImpl_MembersInjector implements bl0.b<HKDLProfileServiceProviderImpl> {
    private final dl0.j<HKDLProfileEnvironment> hkdlProfileEnvironmentProvider;
    private final dl0.j<LightBoxSessionManager> lightBoxSessionManagerProvider;

    private HKDLProfileServiceProviderImpl_MembersInjector(dl0.j<LightBoxSessionManager> jVar, dl0.j<HKDLProfileEnvironment> jVar2) {
        this.lightBoxSessionManagerProvider = jVar;
        this.hkdlProfileEnvironmentProvider = jVar2;
    }

    public static bl0.b<HKDLProfileServiceProviderImpl> create(dl0.j<LightBoxSessionManager> jVar, dl0.j<HKDLProfileEnvironment> jVar2) {
        return new HKDLProfileServiceProviderImpl_MembersInjector(jVar, jVar2);
    }

    public static void injectHkdlProfileEnvironment(HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl, HKDLProfileEnvironment hKDLProfileEnvironment) {
        hKDLProfileServiceProviderImpl.hkdlProfileEnvironment = hKDLProfileEnvironment;
    }

    public static void injectLightBoxSessionManager(HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl, LightBoxSessionManager lightBoxSessionManager) {
        hKDLProfileServiceProviderImpl.lightBoxSessionManager = lightBoxSessionManager;
    }

    public void injectMembers(HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl) {
        injectLightBoxSessionManager(hKDLProfileServiceProviderImpl, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
        injectHkdlProfileEnvironment(hKDLProfileServiceProviderImpl, (HKDLProfileEnvironment) this.hkdlProfileEnvironmentProvider.get());
    }
}
