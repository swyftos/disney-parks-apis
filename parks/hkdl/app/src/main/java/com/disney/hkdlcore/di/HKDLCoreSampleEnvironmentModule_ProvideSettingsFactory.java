package com.disney.hkdlcore.di;

import android.content.Context;
import ap.f;
import com.disney.wdpro.commons.settings.b;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class HKDLCoreSampleEnvironmentModule_ProvideSettingsFactory implements e<b<HKDLCoreEnvironmentModel>> {
    private final j<Context> contextProvider;
    private final j<CoreEnvironmentInstanceCreator> coreEnvironmentInstanceCreatorProvider;
    private final j<f> decryptionHandlerProvider;
    private final HKDLCoreSampleEnvironmentModule module;

    private HKDLCoreSampleEnvironmentModule_ProvideSettingsFactory(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<f> jVar2, j<CoreEnvironmentInstanceCreator> jVar3) {
        this.module = hKDLCoreSampleEnvironmentModule;
        this.contextProvider = jVar;
        this.decryptionHandlerProvider = jVar2;
        this.coreEnvironmentInstanceCreatorProvider = jVar3;
    }

    public static HKDLCoreSampleEnvironmentModule_ProvideSettingsFactory create(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, j<Context> jVar, j<f> jVar2, j<CoreEnvironmentInstanceCreator> jVar3) {
        return new HKDLCoreSampleEnvironmentModule_ProvideSettingsFactory(hKDLCoreSampleEnvironmentModule, jVar, jVar2, jVar3);
    }

    public static b<HKDLCoreEnvironmentModel> provideSettings(HKDLCoreSampleEnvironmentModule hKDLCoreSampleEnvironmentModule, Context context, f fVar, CoreEnvironmentInstanceCreator coreEnvironmentInstanceCreator) {
        return (b) i.e(hKDLCoreSampleEnvironmentModule.provideSettings(context, fVar, coreEnvironmentInstanceCreator));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public b<HKDLCoreEnvironmentModel> m317get() {
        return provideSettings(this.module, (Context) this.contextProvider.get(), (f) this.decryptionHandlerProvider.get(), (CoreEnvironmentInstanceCreator) this.coreEnvironmentInstanceCreatorProvider.get());
    }
}
