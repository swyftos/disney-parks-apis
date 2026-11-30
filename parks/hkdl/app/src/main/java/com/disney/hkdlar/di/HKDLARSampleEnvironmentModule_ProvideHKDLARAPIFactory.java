package com.disney.hkdlar.di;

import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARSampleEnvironmentModule_ProvideHKDLARAPIFactory implements e<HKDLARHttpAPI> {
    private final HKDLARSampleEnvironmentModule module;
    private final j<HKDLRetrofitManager> retrofitProvider;

    private HKDLARSampleEnvironmentModule_ProvideHKDLARAPIFactory(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<HKDLRetrofitManager> jVar) {
        this.module = hKDLARSampleEnvironmentModule;
        this.retrofitProvider = jVar;
    }

    public static HKDLARSampleEnvironmentModule_ProvideHKDLARAPIFactory create(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<HKDLRetrofitManager> jVar) {
        return new HKDLARSampleEnvironmentModule_ProvideHKDLARAPIFactory(hKDLARSampleEnvironmentModule, jVar);
    }

    public static HKDLARHttpAPI provideHKDLARAPI(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, HKDLRetrofitManager hKDLRetrofitManager) {
        return (HKDLARHttpAPI) i.e(hKDLARSampleEnvironmentModule.provideHKDLARAPI(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLARHttpAPI m258get() {
        return provideHKDLARAPI(this.module, (HKDLRetrofitManager) this.retrofitProvider.get());
    }
}
