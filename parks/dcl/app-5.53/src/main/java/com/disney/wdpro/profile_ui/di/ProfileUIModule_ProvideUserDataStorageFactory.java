package com.disney.wdpro.profile_ui.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
