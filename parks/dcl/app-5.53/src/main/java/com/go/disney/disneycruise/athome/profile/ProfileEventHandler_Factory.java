package com.go.disney.disneycruise.athome.profile;

import com.disney.wdpro.httpclient.authentication.UserDataStorage;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.business.UserApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class ProfileEventHandler_Factory implements Factory<ProfileEventHandler> {
    private final Provider<ProfileManager> profileManagerProvider;
    private final Provider<UserApiClient> userApiClientProvider;
    private final Provider<UserDataStorage> userDataStorageProvider;

    private ProfileEventHandler_Factory(Provider<ProfileManager> profileManagerProvider, Provider<UserApiClient> userApiClientProvider, Provider<UserDataStorage> userDataStorageProvider) {
        this.profileManagerProvider = profileManagerProvider;
        this.userApiClientProvider = userApiClientProvider;
        this.userDataStorageProvider = userDataStorageProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ProfileEventHandler m421get() {
        return newInstance((ProfileManager) this.profileManagerProvider.get(), (UserApiClient) this.userApiClientProvider.get(), (UserDataStorage) this.userDataStorageProvider.get());
    }

    public static ProfileEventHandler_Factory create(Provider<ProfileManager> profileManagerProvider, Provider<UserApiClient> userApiClientProvider, Provider<UserDataStorage> userDataStorageProvider) {
        return new ProfileEventHandler_Factory(profileManagerProvider, userApiClientProvider, userDataStorageProvider);
    }

    public static ProfileEventHandler newInstance(ProfileManager profileManager, UserApiClient userApiClient, UserDataStorage userDataStorage) {
        return new ProfileEventHandler(profileManager, userApiClient, userDataStorage);
    }
}
