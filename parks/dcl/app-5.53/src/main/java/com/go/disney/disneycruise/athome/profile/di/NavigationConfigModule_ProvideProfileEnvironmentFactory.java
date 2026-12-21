package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.service.model.ProfileEnvironment;
import com.go.disney.disneycruise.athome.profile.settings.SettingsBackedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class NavigationConfigModule_ProvideProfileEnvironmentFactory implements Factory<ProfileEnvironment> {
    private final Provider<SettingsBackedEnvironment> backingProvider;

    private NavigationConfigModule_ProvideProfileEnvironmentFactory(Provider<SettingsBackedEnvironment> backingProvider) {
        this.backingProvider = backingProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileEnvironment m456get() {
        return provideProfileEnvironment((SettingsBackedEnvironment) this.backingProvider.get());
    }

    public static NavigationConfigModule_ProvideProfileEnvironmentFactory create(Provider<SettingsBackedEnvironment> backingProvider) {
        return new NavigationConfigModule_ProvideProfileEnvironmentFactory(backingProvider);
    }

    public static ProfileEnvironment provideProfileEnvironment(SettingsBackedEnvironment backing) {
        return (ProfileEnvironment) Preconditions.checkNotNullFromProvides(NavigationConfigModule.provideProfileEnvironment(backing));
    }
}
