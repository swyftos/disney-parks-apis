package com.disney.hkdlcore.di;

import dl0.e;
import dl0.i;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideAkamaiManagerFactory implements e<kw.a> {
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideAkamaiManagerFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        this.module = hKDLCoreSampleEnvironmentModule;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideAkamaiManagerFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return new HKDLCoreSampleEnvironmentModule_ProvideAkamaiManagerFactory(hKDLCoreSampleEnvironmentModule);
    }

    public static kw.a provideAkamaiManager(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule) {
        return (kw.a) i.e(hKDLCoreSampleEnvironmentModule.provideAkamaiManager());
    }

    public kw.a get() {
        return provideAkamaiManager(this.module);
    }
}
