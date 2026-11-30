package com.disney.hkdlar.di.interfaces;

import com.disney.hkdlar.di.HKDLAREnvironmentModel;
import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLAREnvironmentModule_ProvideEnvironmentModelFactory implements e<HKDLAREnvironmentModel> {
    private final j<b<HKDLAREnvironmentModel>> appSettingsProvider;
    private final HKDLAREnvironmentModule module;

    private HKDLAREnvironmentModule_ProvideEnvironmentModelFactory(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<b<HKDLAREnvironmentModel>> jVar) {
        this.module = hKDLAREnvironmentModule;
        this.appSettingsProvider = jVar;
    }

    public static HKDLAREnvironmentModule_ProvideEnvironmentModelFactory create(HKDLAREnvironmentModule hKDLAREnvironmentModule, j<b<HKDLAREnvironmentModel>> jVar) {
        return new HKDLAREnvironmentModule_ProvideEnvironmentModelFactory(hKDLAREnvironmentModule, jVar);
    }

    public static HKDLAREnvironmentModel provideEnvironmentModel(HKDLAREnvironmentModule hKDLAREnvironmentModule, b<HKDLAREnvironmentModel> bVar) {
        return (HKDLAREnvironmentModel) i.e(hKDLAREnvironmentModule.provideEnvironmentModel(bVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HKDLAREnvironmentModel m261get() {
        return provideEnvironmentModel(this.module, (b) this.appSettingsProvider.get());
    }
}
