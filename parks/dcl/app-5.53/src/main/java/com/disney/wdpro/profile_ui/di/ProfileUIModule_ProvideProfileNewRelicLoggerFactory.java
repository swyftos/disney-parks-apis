package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.profile_ui.utils.ProfileNewRelicLogger;
import com.disney.wdpro.service.model.ProfileEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileUIModule_ProvideProfileNewRelicLoggerFactory implements Factory<ProfileNewRelicLogger> {
    private final Provider<CrashHelper> crashHelperProvider;
    private final ProfileUIModule module;
    private final Provider<ProfileEnvironment> profileEnvironmentProvider;

    public ProfileUIModule_ProvideProfileNewRelicLoggerFactory(ProfileUIModule profileUIModule, Provider<CrashHelper> provider, Provider<ProfileEnvironment> provider2) {
        this.module = profileUIModule;
        this.crashHelperProvider = provider;
        this.profileEnvironmentProvider = provider2;
    }

    @Override // javax.inject.Provider
    public ProfileNewRelicLogger get() {
        return provideProfileNewRelicLogger(this.module, this.crashHelperProvider.get(), this.profileEnvironmentProvider.get());
    }

    public static ProfileUIModule_ProvideProfileNewRelicLoggerFactory create(ProfileUIModule profileUIModule, Provider<CrashHelper> provider, Provider<ProfileEnvironment> provider2) {
        return new ProfileUIModule_ProvideProfileNewRelicLoggerFactory(profileUIModule, provider, provider2);
    }

    public static ProfileNewRelicLogger provideProfileNewRelicLogger(ProfileUIModule profileUIModule, CrashHelper crashHelper, ProfileEnvironment profileEnvironment) {
        return (ProfileNewRelicLogger) Preconditions.checkNotNullFromProvides(profileUIModule.provideProfileNewRelicLogger(crashHelper, profileEnvironment));
    }
}
