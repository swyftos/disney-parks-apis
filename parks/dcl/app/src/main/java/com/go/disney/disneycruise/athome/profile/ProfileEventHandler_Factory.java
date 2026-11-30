package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class ProfileEventHandler_Factory implements Factory<ProfileEventHandler> {
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<UserApiClient> userApiClientProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    private ProfileEventHandler_Factory(Provider<ProfileManager> profileManagerProvider, Provider<UserApiClient> userApiClientProvider, Provider<UserDataStorage> userDataStorageProvider) {
        this.profileManagerProvider = profileManagerProvider;
        this.userApiClientProvider = userApiClientProvider;
        this.userDataStorageProvider = userDataStorageProvider;
    }

    @Override // javax.inject.Provider
    public ProfileEventHandler get() {
        return newInstance(this.profileManagerProvider.get(), this.userApiClientProvider.get(), this.userDataStorageProvider.get());
    }

    public static ProfileEventHandler_Factory create(Provider<ProfileManager> profileManagerProvider, Provider<UserApiClient> userApiClientProvider, Provider<UserDataStorage> userDataStorageProvider) {
        return new ProfileEventHandler_Factory(profileManagerProvider, userApiClientProvider, userDataStorageProvider);
    }

    public static ProfileEventHandler newInstance(ProfileManager profileManager, UserApiClient userApiClient, UserDataStorage userDataStorage) {
        return new ProfileEventHandler(profileManager, userApiClient, userDataStorage);
    }
}
