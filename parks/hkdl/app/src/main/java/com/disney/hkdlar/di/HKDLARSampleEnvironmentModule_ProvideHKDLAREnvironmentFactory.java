package com.disney.hkdlar.di;

import com.disney.hkdlar.di.interfaces.HKDLAREnvironment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARSampleEnvironmentModule_ProvideHKDLAREnvironmentFactory implements e<HKDLAREnvironment> {
    private final j<HKDLAREnvironmentModel> environmentProvider;
    private final HKDLARSampleEnvironmentModule module;

    private HKDLARSampleEnvironmentModule_ProvideHKDLAREnvironmentFactory(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<HKDLAREnvironmentModel> jVar) {
        this.module = hKDLARSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLARSampleEnvironmentModule_ProvideHKDLAREnvironmentFactory create(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<HKDLAREnvironmentModel> jVar) {
        return new HKDLARSampleEnvironmentModule_ProvideHKDLAREnvironmentFactory(hKDLARSampleEnvironmentModule, jVar);
    }

    public static HKDLAREnvironment provideHKDLAREnvironment(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, HKDLAREnvironmentModel hKDLAREnvironmentModel) {
        return (HKDLAREnvironment) i.e(hKDLARSampleEnvironmentModule.provideHKDLAREnvironment(hKDLAREnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLAREnvironment m259get() {
        return provideHKDLAREnvironment(this.module, (HKDLAREnvironmentModel) this.environmentProvider.get());
    }
}
