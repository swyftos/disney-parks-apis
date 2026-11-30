package com.disney.hkdlar.di.interfaces;

import android.content.Context;
import ap.f;
import com.disney.hkdlar.di.HKDLAREnvironmentModel;
import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLAREnvironmentModule_ProvideSettingsFactory implements e<b<HKDLAREnvironmentModel>> {
    private final j<Context> contextProvider;
    private final j<f> decryptionHandlerProvider;
    private final HKDLAREnvironmentModule module;

    private HKDLAREnvironmentModule_ProvideSettingsFactory(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<Context> jVar, j<f> jVar2) {
        this.module = hKDLAREnvironmentModule;
        this.contextProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
    }

    public static HKDLAREnvironmentModule_ProvideSettingsFactory create(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<Context> jVar, j<f> jVar2) {
        return new HKDLAREnvironmentModule_ProvideSettingsFactory(hKDLAREnvironmentModule, jVar, jVar2);
    }

    public static b<HKDLAREnvironmentModel> provideSettings(HKDLAREnvironmentModule hKDLAREnvironmentModule, Context context, f fVar) {
        return (b) i.e(hKDLAREnvironmentModule.provideSettings(context, fVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public b<HKDLAREnvironmentModel> m264get() {
        return provideSettings(this.module, (Context) this.contextProvider.get(), (f) this.decryptionHandlerProvider.get());
    }
}
