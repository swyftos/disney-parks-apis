package com.disney.wdpro.profile_ui.manager;

import android.content.Context;
import com.disney.wdpro.service.business.UserApiClient;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ProfileManagerImpl_Factory implements Factory {
    private final Provider<Context> contextProvider;
    private final Provider<UserApiClient> userApiClientProvider;

    public ProfileManagerImpl_Factory(Provider<Context> provider, Provider<UserApiClient> provider2) {
        this.contextProvider = provider;
        this.userApiClientProvider = provider2;
    }

    public static ProfileManagerImpl_Factory create(Provider<Context> provider, Provider<UserApiClient> provider2) {
        return new ProfileManagerImpl_Factory(provider, provider2);
    }

    public static ProfileManagerImpl newProfileManagerImpl(Context context, UserApiClient userApiClient) {
        return new ProfileManagerImpl(context, userApiClient);
    }

    public static ProfileManagerImpl provideInstance(Provider<Context> provider, Provider<UserApiClient> provider2) {
        return new ProfileManagerImpl(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ProfileManagerImpl get() {
        return provideInstance(this.contextProvider, this.userApiClientProvider);
    }
}
