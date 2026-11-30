package com.disney.hkdlar.di.interfaces;

import com.disney.hkdlar.di.HKDLAREnvironmentModel;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLAREnvironmentModule_ProvideHKDLAREnvironmentFactory implements e<HKDLAREnvironment> {
    private final j<HKDLAREnvironmentModel> environmentProvider;
    private final HKDLAREnvironmentModule module;

    private HKDLAREnvironmentModule_ProvideHKDLAREnvironmentFactory(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<HKDLAREnvironmentModel> jVar) {
        this.module = hKDLAREnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLAREnvironmentModule_ProvideHKDLAREnvironmentFactory create(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<HKDLAREnvironmentModel> jVar) {
        return new HKDLAREnvironmentModule_ProvideHKDLAREnvironmentFactory(hKDLAREnvironmentModule, jVar);
    }

    public static HKDLAREnvironment provideHKDLAREnvironment(HKDLAREnvironmentModule hKDLAREnvironmentModule, HKDLAREnvironmentModel hKDLAREnvironmentModel) {
        return (HKDLAREnvironment) i.e(hKDLAREnvironmentModule.provideHKDLAREnvironment(hKDLAREnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLAREnvironment m263get() {
        return provideHKDLAREnvironment(this.module, (HKDLAREnvironmentModel) this.environmentProvider.get());
    }
}
