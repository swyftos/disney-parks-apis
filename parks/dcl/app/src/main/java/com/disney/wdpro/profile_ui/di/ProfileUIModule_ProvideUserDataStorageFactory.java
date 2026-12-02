package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class ProfileUIModule_ProvideUserDataStorageFactory implements Factory<UserDataStorage> {
    private final Provider<Context> contextProvider;
    private final ProfileUIModule module;

    public ProfileUIModule_ProvideUserDataStorageFactory(ProfileUIModule profileUIModule, Provider<Context> provider) {
        this.module = profileUIModule;
        this.contextProvider = provider;
    }

    @Override // javax.inject.Provider
    public UserDataStorage get() {
        return provideUserDataStorage(this.module, this.contextProvider.get());
    }

    public static ProfileUIModule_ProvideUserDataStorageFactory create(ProfileUIModule profileUIModule, Provider<Context> provider) {
        return new ProfileUIModule_ProvideUserDataStorageFactory(profileUIModule, provider);
    }

    public static UserDataStorage provideUserDataStorage(ProfileUIModule profileUIModule, Context context) {
        return (UserDataStorage) Preconditions.checkNotNullFromProvides(profileUIModule.provideUserDataStorage(context));
    }
}
