package com.go.disney.disneycruise.athome.profile.di;

import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProviderImpl;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class DCLProfileModule_ProvidesProfileConfigurationFactory implements Factory<ProfileConfiguration> {
    private final DCLProfileModule module;
    private final Provider<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProvider;
    private final Provider<Settings> settingsProvider;

    private DCLProfileModule_ProvidesProfileConfigurationFactory(DCLProfileModule module, Provider<Settings> settingsProvider, Provider<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProvider) {
        this.module = module;
        this.settingsProvider = settingsProvider;
        this.profileNavEntriesBuilderProvider = profileNavEntriesBuilderProvider;
    }

    @Override // javax.inject.Provider
    public ProfileConfiguration get() {
        return providesProfileConfiguration(this.module, this.settingsProvider.get(), this.profileNavEntriesBuilderProvider.get());
    }

    public static DCLProfileModule_ProvidesProfileConfigurationFactory create(DCLProfileModule module, Provider<Settings> settingsProvider, Provider<ProfileNavEntriesBuilderProviderImpl> profileNavEntriesBuilderProvider) {
        return new DCLProfileModule_ProvidesProfileConfigurationFactory(module, settingsProvider, profileNavEntriesBuilderProvider);
    }

    public static ProfileConfiguration providesProfileConfiguration(DCLProfileModule instance, Settings settings, ProfileNavEntriesBuilderProviderImpl profileNavEntriesBuilderProvider) {
        return (ProfileConfiguration) Preconditions.checkNotNullFromProvides(instance.providesProfileConfiguration(settings, profileNavEntriesBuilderProvider));
    }
}
