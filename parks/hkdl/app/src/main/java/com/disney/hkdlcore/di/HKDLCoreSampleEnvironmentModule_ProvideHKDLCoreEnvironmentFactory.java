package com.disney.hkdlcore.di;

import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideHKDLCoreEnvironmentFactory implements e<HKDLCoreEnvironmentProvider> {
    private final j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideHKDLCoreEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideHKDLCoreEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideHKDLCoreEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static HKDLCoreEnvironmentProvider provideHKDLCoreEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (HKDLCoreEnvironmentProvider) i.e(hKDLCoreSampleEnvironmentModule.provideHKDLCoreEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreEnvironmentProvider m314get() {
        return provideHKDLCoreEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
