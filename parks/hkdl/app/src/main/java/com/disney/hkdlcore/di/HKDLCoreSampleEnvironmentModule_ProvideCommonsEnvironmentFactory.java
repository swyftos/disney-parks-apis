package com.disney.hkdlcore.di;

import com.disney.wdpro.commons.j;
import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideCommonsEnvironmentFactory implements e<j> {
    private final dl0.j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideCommonsEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, dl0.j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideCommonsEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, dl0.j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideCommonsEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static j provideCommonsEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (j) i.e(hKDLCoreSampleEnvironmentModule.provideCommonsEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public j m309get() {
        return provideCommonsEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
