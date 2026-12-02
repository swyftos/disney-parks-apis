package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.model.AvatarSorter;
import com.disney.wdpro.profile_ui.model.DefaultAvatarSorter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ProfileUIModule_ProvidesAvatarSorterFactory implements Factory<AvatarSorter> {
    private final ProfileUIModule module;
    private final Provider<DefaultAvatarSorter> sorterProvider;

    public ProfileUIModule_ProvidesAvatarSorterFactory(ProfileUIModule profileUIModule, Provider<DefaultAvatarSorter> provider) {
        this.module = profileUIModule;
        this.sorterProvider = provider;
    }

    @Override // javax.inject.Provider
    public AvatarSorter get() {
        return providesAvatarSorter(this.module, this.sorterProvider.get());
    }

    public static ProfileUIModule_ProvidesAvatarSorterFactory create(ProfileUIModule profileUIModule, Provider<DefaultAvatarSorter> provider) {
        return new ProfileUIModule_ProvidesAvatarSorterFactory(profileUIModule, provider);
    }

    public static AvatarSorter providesAvatarSorter(ProfileUIModule profileUIModule, DefaultAvatarSorter defaultAvatarSorter) {
        return (AvatarSorter) Preconditions.checkNotNullFromProvides(profileUIModule.providesAvatarSorter(defaultAvatarSorter));
    }
}
