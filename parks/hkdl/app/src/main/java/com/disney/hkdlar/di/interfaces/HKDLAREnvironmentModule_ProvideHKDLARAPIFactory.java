package com.disney.hkdlar.di.interfaces;

import com.disney.hkdlar.unity.interfaces.HKDLARHttpAPI;
import com.disney.hkdlcore.di.managers.HKDLRetrofitManager;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLAREnvironmentModule_ProvideHKDLARAPIFactory implements e<HKDLARHttpAPI> {
    private final HKDLAREnvironmentModule module;
    private final j<HKDLRetrofitManager> retrofitProvider;

    private HKDLAREnvironmentModule_ProvideHKDLARAPIFactory(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<HKDLRetrofitManager> jVar) {
        this.module = hKDLAREnvironmentModule;
        this.retrofitProvider = jVar;
    }

    public static HKDLAREnvironmentModule_ProvideHKDLARAPIFactory create(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<HKDLRetrofitManager> jVar) {
        return new HKDLAREnvironmentModule_ProvideHKDLARAPIFactory(hKDLAREnvironmentModule, jVar);
    }

    public static HKDLARHttpAPI provideHKDLARAPI(HKDLAREnvironmentModule hKDLAREnvironmentModule, HKDLRetrofitManager hKDLRetrofitManager) {
        return (HKDLARHttpAPI) i.e(hKDLAREnvironmentModule.provideHKDLARAPI(hKDLRetrofitManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLARHttpAPI m262get() {
        return provideHKDLARAPI(this.module, (HKDLRetrofitManager) this.retrofitProvider.get());
    }
}
