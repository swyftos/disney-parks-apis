package com.disney.hkdlcore.di;

import dl0.e;
import dl0.i;
import ep.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideCouchBaseEnvironmentFactory implements e<j> {
    private final dl0.j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideCouchBaseEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, dl0.j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideCouchBaseEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, dl0.j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideCouchBaseEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static j provideCouchBaseEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (j) i.e(hKDLCoreSampleEnvironmentModule.provideCouchBaseEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public j m310get() {
        return provideCouchBaseEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
