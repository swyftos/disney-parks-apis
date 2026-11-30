package com.disney.hkdlar.di;

import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARSampleEnvironmentModule_ProvideEnvironmentModelFactory implements e<HKDLAREnvironmentModel> {
    private final j<b<HKDLAREnvironmentModel>> appSettingsProvider;
    private final HKDLARSampleEnvironmentModule module;

    private HKDLARSampleEnvironmentModule_ProvideEnvironmentModelFactory(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<b<HKDLAREnvironmentModel>> jVar) {
        this.module = hKDLARSampleEnvironmentModule;
        this.appSettingsProvider = jVar;
    }

    public static HKDLARSampleEnvironmentModule_ProvideEnvironmentModelFactory create(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<b<HKDLAREnvironmentModel>> jVar) {
        return new HKDLARSampleEnvironmentModule_ProvideEnvironmentModelFactory(hKDLARSampleEnvironmentModule, jVar);
    }

    public static HKDLAREnvironmentModel provideEnvironmentModel(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, b<HKDLAREnvironmentModel> bVar) {
        return (HKDLAREnvironmentModel) i.e(hKDLARSampleEnvironmentModule.provideEnvironmentModel(bVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLAREnvironmentModel m257get() {
        return provideEnvironmentModel(this.module, (b) this.appSettingsProvider.get());
    }
}
