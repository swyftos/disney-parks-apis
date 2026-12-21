package com.disney.wdpro.profile_ui;

import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ProfileNavEntriesBuilderProviderImpl_Factory implements Factory<ProfileNavEntriesBuilderProviderImpl> {
    private final Provider<ProfilePluginProvider> profilePluginProvider;

    public ProfileNavEntriesBuilderProviderImpl_Factory(Provider<ProfilePluginProvider> provider) {
        this.profilePluginProvider = provider;
    }

    @Override // javax.inject.Provider
    public ProfileNavEntriesBuilderProviderImpl get() {
        return newInstance(this.profilePluginProvider.get());
    }

    public static ProfileNavEntriesBuilderProviderImpl_Factory create(Provider<ProfilePluginProvider> provider) {
        return new ProfileNavEntriesBuilderProviderImpl_Factory(provider);
    }

    public static ProfileNavEntriesBuilderProviderImpl newInstance(ProfilePluginProvider profilePluginProvider) {
        return new ProfileNavEntriesBuilderProviderImpl(profilePluginProvider);
    }
}
