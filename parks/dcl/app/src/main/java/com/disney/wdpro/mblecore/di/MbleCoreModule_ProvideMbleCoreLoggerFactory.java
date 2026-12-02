package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreLogger;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleCoreModule_ProvideMbleCoreLoggerFactory implements Factory<MbleCoreLogger> {
    private final Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleCoreLoggerFactory(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        this.module = module;
        this.mbleFeatureConfigProvider = mbleFeatureConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreLogger m9799get() {
        return provideMbleCoreLogger(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }

    public static MbleCoreModule_ProvideMbleCoreLoggerFactory create(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        return new MbleCoreModule_ProvideMbleCoreLoggerFactory(module, mbleFeatureConfigProvider);
    }

    public static MbleCoreLogger provideMbleCoreLogger(MbleCoreModule instance, MbleCoreFeatureConfig mbleFeatureConfig) {
        return (MbleCoreLogger) Preconditions.checkNotNullFromProvides(instance.provideMbleCoreLogger(mbleFeatureConfig));
    }
}
