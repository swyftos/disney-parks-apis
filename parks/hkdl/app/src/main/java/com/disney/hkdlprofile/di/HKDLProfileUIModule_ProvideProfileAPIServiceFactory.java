package com.disney.hkdlprofile.di;

import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import com.disney.hkdlprofile.network.ProfileApiService;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class HKDLProfileUIModule_ProvideProfileAPIServiceFactory implements e<ProfileApiService> {
    private final HKDLProfileUIModule module;
    private final j<HKDLRetrofitManager> retrofitManagerProvider;

    private HKDLProfileUIModule_ProvideProfileAPIServiceFactory(HKDLProfileUIModule hKDLProfileUIModule, j<HKDLRetrofitManager> jVar) {
        this.module = hKDLProfileUIModule;
        this.retrofitManagerProvider = jVar;
    }

    public static HKDLProfileUIModule_ProvideProfileAPIServiceFactory create(HKDLProfileUIModule hKDLProfileUIModule, j<HKDLRetrofitManager> jVar) {
        return new HKDLProfileUIModule_ProvideProfileAPIServiceFactory(hKDLProfileUIModule, jVar);
    }

    public static ProfileApiService provideProfileAPIService(HKDLProfileUIModule hKDLProfileUIModule, HKDLRetrofitManager hKDLRetrofitManager) {
        return (ProfileApiService) i.e(hKDLProfileUIModule.provideProfileAPIService(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileApiService m32get() {
        return provideProfileAPIService(this.module, (HKDLRetrofitManager) this.retrofitManagerProvider.get());
    }
}
