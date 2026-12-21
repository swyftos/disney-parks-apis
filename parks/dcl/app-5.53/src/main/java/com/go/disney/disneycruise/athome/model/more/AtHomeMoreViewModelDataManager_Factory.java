package com.go.disney.disneycruise.athome.model.more;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreViewModelDataManager_Factory implements Factory<AtHomeMoreViewModelDataManager> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final Provider<ResourceProvider> resourceProvider;

    private AtHomeMoreViewModelDataManager_Factory(Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ResourceProvider> resourceProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.resourceProvider = resourceProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AtHomeMoreViewModelDataManager m388get() {
        return newInstance((AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (ResourceProvider) this.resourceProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get());
    }

    public static AtHomeMoreViewModelDataManager_Factory create(Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ResourceProvider> resourceProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new AtHomeMoreViewModelDataManager_Factory(atHomeConfigPreferenceProvider, resourceProvider, authenticationManagerProvider, atHomeGuestDataProvider);
    }

    public static AtHomeMoreViewModelDataManager newInstance(AtHomeConfigPreference atHomeConfigPreference, ResourceProvider resourceProvider, AuthenticationManager authenticationManager, AtHomeGuestData atHomeGuestData) {
        return new AtHomeMoreViewModelDataManager(atHomeConfigPreference, resourceProvider, authenticationManager, atHomeGuestData);
    }
}
