package com.disney.wdpro.mblecore.di;

import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes4.dex */
public final class MbleCoreModule_ProvideMbleUserInfoFactory implements Factory<MbleUserInfo> {
    private final Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider;
    private final MbleCoreModule module;

    private MbleCoreModule_ProvideMbleUserInfoFactory(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        this.module = module;
        this.mbleFeatureConfigProvider = mbleFeatureConfigProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MbleUserInfo m9803get() {
        return provideMbleUserInfo(this.module, (MbleCoreFeatureConfig) this.mbleFeatureConfigProvider.get());
    }

    public static MbleCoreModule_ProvideMbleUserInfoFactory create(MbleCoreModule module, Provider<MbleCoreFeatureConfig> mbleFeatureConfigProvider) {
        return new MbleCoreModule_ProvideMbleUserInfoFactory(module, mbleFeatureConfigProvider);
    }

    public static MbleUserInfo provideMbleUserInfo(MbleCoreModule instance, MbleCoreFeatureConfig mbleFeatureConfig) {
        return (MbleUserInfo) Preconditions.checkNotNullFromProvides(instance.provideMbleUserInfo(mbleFeatureConfig));
    }
}
