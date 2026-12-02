package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleCoreToggles;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleCoreModule_ProvideMbleCoreTogglesFactory implements Factory<MbleCoreToggles> {
    private final Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleCoreTogglesFactory(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        this.module = module;
        this.mbleFeatureConfigProvider = mbleFeatureConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleCoreToggles m9800get() {
        return provideMbleCoreToggles(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }

    public static MbleCoreModule_ProvideMbleCoreTogglesFactory create(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        return new MbleCoreModule_ProvideMbleCoreTogglesFactory(module, mbleFeatureConfigProvider);
    }

    public static MbleCoreToggles provideMbleCoreToggles(MbleCoreModule instance, MbleCoreFeatureConfig mbleFeatureConfig) {
        return (MbleCoreToggles) Preconditions.checkNotNullFromProvides(instance.provideMbleCoreToggles(mbleFeatureConfig));
    }
}
