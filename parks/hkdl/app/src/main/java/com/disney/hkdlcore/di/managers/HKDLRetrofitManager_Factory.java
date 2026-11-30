package com.disney.hkdlcore.di.managers;

import android.content.Context;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLRetrofitManager_Factory implements dl0.e<HKDLRetrofitManager> {
    private final j<Context> contextProvider;
    private final j<HKDLCoreEnvironmentProvider> envProvider;

    private HKDLRetrofitManager_Factory(j<HKDLCoreEnvironmentProvider> jVar, j<Context> jVar2) {
        this.envProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static HKDLRetrofitManager_Factory create(j<HKDLCoreEnvironmentProvider> jVar, j<Context> jVar2) {
        return new HKDLRetrofitManager_Factory(jVar, jVar2);
    }

    public static HKDLRetrofitManager newInstance(HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider, Context context) {
        return new HKDLRetrofitManager(hKDLCoreEnvironmentProvider, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLRetrofitManager m321get() {
        return newInstance((HKDLCoreEnvironmentProvider) this.envProvider.get(), (Context) this.contextProvider.get());
    }
}
