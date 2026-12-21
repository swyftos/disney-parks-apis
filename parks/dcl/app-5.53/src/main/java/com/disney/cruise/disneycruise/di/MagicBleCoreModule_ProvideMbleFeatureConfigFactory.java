package com.disney.cruise.disneycruise.di;

import com.disney.cruise.disneycruise.vmtm.MbleCoreEnvironmentInstance;
import com.disney.cruise.disneycruise.vmtm.MbleCoreLoggerImpl;
import com.disney.cruise.disneycruise.vmtm.MbleCoreTogglesInstance;
import com.disney.cruise.disneycruise.vmtm.MbleUserInfoInstance;
import com.disney.wdpro.mblecore.common.MbleCoreFeatureConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class MagicBleCoreModule_ProvideMbleFeatureConfigFactory implements Factory<MbleCoreFeatureConfig> {
    private final Provider<MbleCoreEnvironmentInstance> mbleCoreEnvironmentProvider;
    private final Provider<MbleCoreLoggerImpl> mbleCoreLoggerProvider;
    private final Provider<MbleCoreTogglesInstance> mbleCoreTogglesProvider;
    private final Provider<MbleUserInfoInstance> mbleUserInfoProvider;
    private final MagicBleCoreModule module;

    private MagicBleCoreModule_ProvideMbleFeatureConfigFactory(MagicBleCoreModule module, Provider<MbleCoreEnvironmentInstance> mbleCoreEnvironmentProvider, Provider<MbleUserInfoInstance> mbleUserInfoProvider, Provider<MbleCoreTogglesInstance> mbleCoreTogglesProvider, Provider<MbleCoreLoggerImpl> mbleCoreLoggerProvider) {
        this.module = module;
        this.mbleCoreEnvironmentProvider = mbleCoreEnvironmentProvider;
        this.mbleUserInfoProvider = mbleUserInfoProvider;
        this.mbleCoreTogglesProvider = mbleCoreTogglesProvider;
        this.mbleCoreLoggerProvider = mbleCoreLoggerProvider;
    }

    @Override // javax.inject.Provider
    public MbleCoreFeatureConfig get() {
        return provideMbleFeatureConfig(this.module, this.mbleCoreEnvironmentProvider.get(), this.mbleUserInfoProvider.get(), this.mbleCoreTogglesProvider.get(), this.mbleCoreLoggerProvider.get());
    }

    public static MagicBleCoreModule_ProvideMbleFeatureConfigFactory create(MagicBleCoreModule module, Provider<MbleCoreEnvironmentInstance> mbleCoreEnvironmentProvider, Provider<MbleUserInfoInstance> mbleUserInfoProvider, Provider<MbleCoreTogglesInstance> mbleCoreTogglesProvider, Provider<MbleCoreLoggerImpl> mbleCoreLoggerProvider) {
        return new MagicBleCoreModule_ProvideMbleFeatureConfigFactory(module, mbleCoreEnvironmentProvider, mbleUserInfoProvider, mbleCoreTogglesProvider, mbleCoreLoggerProvider);
    }

    public static MbleCoreFeatureConfig provideMbleFeatureConfig(MagicBleCoreModule instance, MbleCoreEnvironmentInstance mbleCoreEnvironment, MbleUserInfoInstance mbleUserInfo, MbleCoreTogglesInstance mbleCoreToggles, MbleCoreLoggerImpl mbleCoreLogger) {
        return (MbleCoreFeatureConfig) Preconditions.checkNotNullFromProvides(instance.provideMbleFeatureConfig(mbleCoreEnvironment, mbleUserInfo, mbleCoreToggles, mbleCoreLogger));
    }
}
