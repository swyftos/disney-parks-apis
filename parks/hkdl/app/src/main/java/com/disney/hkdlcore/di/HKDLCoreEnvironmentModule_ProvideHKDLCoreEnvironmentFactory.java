package com.disney.hkdlcore.di;

import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreEnvironmentModule_ProvideHKDLCoreEnvironmentFactory implements e<HKDLCoreEnvironmentProvider> {
    private final j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreEnvironmentModule module;

    private HKDLCoreEnvironmentModule_ProvideHKDLCoreEnvironmentFactory(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreEnvironmentModule_ProvideHKDLCoreEnvironmentFactory create(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreEnvironmentModule_ProvideHKDLCoreEnvironmentFactory(hKDLCoreEnvironmentModule, jVar);
    }

    public static HKDLCoreEnvironmentProvider provideHKDLCoreEnvironment(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (HKDLCoreEnvironmentProvider) i.e(hKDLCoreEnvironmentModule.provideHKDLCoreEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreEnvironmentProvider m300get() {
        return provideHKDLCoreEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
