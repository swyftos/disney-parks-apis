package com.disney.hkdlcore.di;

import ap.f;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideDecryptionHandlerFactory implements e<f> {
    private final j<ap.a> aesDecryptionHandlerProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideDecryptionHandlerFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<ap.a> jVar) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.aesDecryptionHandlerProvider = jVar;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideDecryptionHandlerFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<ap.a> jVar) {
        return new HKDLCoreSampleEnvironmentModule_ProvideDecryptionHandlerFactory(hKDLCoreSampleEnvironmentModule, jVar);
    }

    public static f provideDecryptionHandler(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, ap.a aVar) {
        return (f) i.e(hKDLCoreSampleEnvironmentModule.provideDecryptionHandler(aVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public f m312get() {
        return provideDecryptionHandler(this.module, (ap.a) this.aesDecryptionHandlerProvider.get());
    }
}
