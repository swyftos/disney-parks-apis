package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MbleCoreModule_ProvideMbleEnvironmentFactory implements Factory<MbleCoreEnvironment> {
    private final Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleEnvironmentFactory(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        this.module = module;
        this.mbleFeatureConfigProvider = mbleFeatureConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreEnvironment m9802get() {
        return provideMbleEnvironment(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }

    public static MbleCoreModule_ProvideMbleEnvironmentFactory create(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        return new MbleCoreModule_ProvideMbleEnvironmentFactory(module, mbleFeatureConfigProvider);
    }

    public static MbleCoreEnvironment provideMbleEnvironment(MbleCoreModule instance, MbleCoreFeatureConfig mbleFeatureConfig) {
        return (MbleCoreEnvironment) Preconditions.checkNotNullFromProvides(instance.provideMbleEnvironment(mbleFeatureConfig));
    }
}
