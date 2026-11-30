package com.disney.hkdlar.di;

import android.content.Context;
import ap.f;
import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLARSampleEnvironmentModule_ProvideSettingsFactory implements e<b<HKDLAREnvironmentModel>> {
    private final j<Context> contextProvider;
    private final j<f> decryptionHandlerProvider;
    private final HKDLARSampleEnvironmentModule module;

    private HKDLARSampleEnvironmentModule_ProvideSettingsFactory(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<Context> jVar, j<f> jVar2) {
        this.module = hKDLARSampleEnvironmentModule;
        this.contextProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static HKDLARSampleEnvironmentModule_ProvideSettingsFactory create(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, j<Context> jVar, j<f> jVar2) {
        return new HKDLARSampleEnvironmentModule_ProvideSettingsFactory(hKDLARSampleEnvironmentModule, jVar, jVar2);
    }

    public static b<HKDLAREnvironmentModel> provideSettings(HKDLARSampleEnvironmentModule hKDLARSampleEnvironmentModule, Context context, f fVar) {
        return (b) i.e(hKDLARSampleEnvironmentModule.provideSettings(context, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public b<HKDLAREnvironmentModel> m260get() {
        return provideSettings(this.module, (Context) this.contextProvider.get(), (f) this.decryptionHandlerProvider.get());
    }
}
