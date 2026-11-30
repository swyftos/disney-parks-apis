package com.disney.hkdlcore.di;

import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideEnvironmentFactory implements e<HKDLCoreEnvironmentModel> {
    private final j<b<HKDLCoreEnvironmentModel>> appSettingsProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<b<HKDLCoreEnvironmentModel>> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.appSettingsProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<b<HKDLCoreEnvironmentModel>> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static HKDLCoreEnvironmentModel provideEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, b<HKDLCoreEnvironmentModel> bVar) {
        return (HKDLCoreEnvironmentModel) i.e(hKDLCoreSampleEnvironmentModule.provideEnvironment(bVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLCoreEnvironmentModel m313get() {
        return provideEnvironment(this.module, (b) this.appSettingsProvider.get());
    }
}
