package com.disney.hkdlprofile;

import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlprofile.domain.ProfileUseCase;
import com.disney.hkdlprofile.lightbox.LightBoxSessionManager;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileServiceProviderImpl_Factory implements dl0.e<HKDLProfileServiceProviderImpl> {
    private final dl0.j<HKDLCommonResourceManager> commonResourceManagerProvider;
    private final dl0.j<HKDLProfileEnvironment> hkdlProfileEnvironmentProvider;
    private final dl0.j<LightBoxSessionManager> lightBoxSessionManagerProvider;
    private final dl0.j<ProfileUseCase> profileUseCaseProvider;

    private HKDLProfileServiceProviderImpl_Factory(dl0.j<ProfileUseCase> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<LightBoxSessionManager> jVar3, dl0.j<HKDLProfileEnvironment> jVar4) {
        this.profileUseCaseProvider = jVar;
        this.commonResourceManagerProvider = jVar2;
        this.lightBoxSessionManagerProvider = jVar3;
        this.hkdlProfileEnvironmentProvider = jVar4;
    }

    public static HKDLProfileServiceProviderImpl_Factory create(dl0.j<ProfileUseCase> jVar, dl0.j<HKDLCommonResourceManager> jVar2, dl0.j<LightBoxSessionManager> jVar3, dl0.j<HKDLProfileEnvironment> jVar4) {
        return new HKDLProfileServiceProviderImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static HKDLProfileServiceProviderImpl newInstance(ProfileUseCase profileUseCase, HKDLCommonResourceManager hKDLCommonResourceManager) {
        return new HKDLProfileServiceProviderImpl(profileUseCase, hKDLCommonResourceManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLProfileServiceProviderImpl m1get() {
        HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImplNewInstance = newInstance((ProfileUseCase) this.profileUseCaseProvider.get(), (HKDLCommonResourceManager) this.commonResourceManagerProvider.get());
        HKDLProfileServiceProviderImpl_MembersInjector.injectLightBoxSessionManager(hKDLProfileServiceProviderImplNewInstance, (LightBoxSessionManager) this.lightBoxSessionManagerProvider.get());
        HKDLProfileServiceProviderImpl_MembersInjector.injectHkdlProfileEnvironment(hKDLProfileServiceProviderImplNewInstance, (HKDLProfileEnvironment) this.hkdlProfileEnvironmentProvider.get());
        return hKDLProfileServiceProviderImplNewInstance;
    }
}
