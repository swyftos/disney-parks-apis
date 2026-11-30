package com.disney.hkdlcore.di;

import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreEnvironmentModule_ProvideEnvironmentModelFactory implements e<HKDLCoreEnvironmentModel> {
    private final j<b<HKDLCoreEnvironmentModel>> appSettingsProvider;
    private final HKDLCoreEnvironmentModule module;

    private HKDLCoreEnvironmentModule_ProvideEnvironmentModelFactory(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, j<b<HKDLCoreEnvironmentModel>> jVar) {
        this.module = hKDLCoreEnvironmentModule;
        this.appSettingsProvider = jVar;
    }

    public static HKDLCoreEnvironmentModule_ProvideEnvironmentModelFactory create(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, j<b<HKDLCoreEnvironmentModel>> jVar) {
        return new HKDLCoreEnvironmentModule_ProvideEnvironmentModelFactory(hKDLCoreEnvironmentModule, jVar);
    }

    public static HKDLCoreEnvironmentModel provideEnvironmentModel(HKDLCoreEnvironmentModule hKDLCoreEnvironmentModule, b<HKDLCoreEnvironmentModel> bVar) {
        return (HKDLCoreEnvironmentModel) i.e(hKDLCoreEnvironmentModule.provideEnvironmentModel(bVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreEnvironmentModel m299get() {
        return provideEnvironmentModel(this.module, (b) this.appSettingsProvider.get());
    }
}
