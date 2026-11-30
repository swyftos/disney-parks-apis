package com.disney.hkdlcore.di;

import com.disney.wdpro.httpclient.authentication.AuthEnvironment;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideAuthEnvironmentFactory implements e<AuthEnvironment> {
    private final j<HKDLCoreEnvironmentModel> environmentProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideAuthEnvironmentFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.environmentProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideAuthEnvironmentFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<HKDLCoreEnvironmentModel> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideAuthEnvironmentFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static AuthEnvironment provideAuthEnvironment(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, HKDLCoreEnvironmentModel hKDLCoreEnvironmentModel) {
        return (AuthEnvironment) i.e(hKDLCoreSampleEnvironmentModule.provideAuthEnvironment(hKDLCoreEnvironmentModel));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AuthEnvironment m305get() {
        return provideAuthEnvironment(this.module, (HKDLCoreEnvironmentModel) this.environmentProvider.get());
    }
}
