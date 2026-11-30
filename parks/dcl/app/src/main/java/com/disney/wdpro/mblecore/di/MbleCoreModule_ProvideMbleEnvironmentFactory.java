package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreEnvironment;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class MbleCoreModule_ProvideMbleEnvironmentFactory implements Factory<MbleCoreEnvironment> {
    private final Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleEnvironmentFactory(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        this.module = module;
        this.mbleFeatureConfigProvider = mbleFeatureConfigProvider;
    }

    @Override // javax.inject.Provider
    public MbleCoreEnvironment get() {
        return provideMbleEnvironment(this.module, this.mbleFeatureConfigProvider.get());
    }

    public static MbleCoreModule_ProvideMbleEnvironmentFactory create(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        return new MbleCoreModule_ProvideMbleEnvironmentFactory(module, mbleFeatureConfigProvider);
    }

    public static MbleCoreEnvironment provideMbleEnvironment(MbleCoreModule instance, MbleCoreFeatureConfig mbleFeatureConfig) {
        return (MbleCoreEnvironment) Preconditions.checkNotNullFromProvides(instance.provideMbleEnvironment(mbleFeatureConfig));
    }
}
