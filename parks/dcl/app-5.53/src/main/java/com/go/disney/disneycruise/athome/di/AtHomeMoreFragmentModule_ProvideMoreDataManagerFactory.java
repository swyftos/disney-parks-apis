package com.go.disney.disneycruise.athome.di;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.more.data.MoreDataManager;
import com.go.disney.disneycruise.util.ResourceProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory implements Factory<MoreDataManager> {
    private final Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider;
    private final Provider<AtHomeGuestData> atHomeGuestDataProvider;
    private final Provider<AuthenticationManager> authenticationManagerProvider;
    private final AtHomeMoreFragmentModule module;
    private final Provider<ResourceProvider> resourceProvider;

    private AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ResourceProvider> resourceProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        this.module = module;
        this.atHomeConfigPreferenceProvider = atHomeConfigPreferenceProvider;
        this.resourceProvider = resourceProvider;
        this.authenticationManagerProvider = authenticationManagerProvider;
        this.atHomeGuestDataProvider = atHomeGuestDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MoreDataManager m290get() {
        return provideMoreDataManager(this.module, (AtHomeConfigPreference) this.atHomeConfigPreferenceProvider.get(), (ResourceProvider) this.resourceProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (AtHomeGuestData) this.atHomeGuestDataProvider.get());
    }

    public static AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory create(AtHomeMoreFragmentModule module, Provider<AtHomeConfigPreference> atHomeConfigPreferenceProvider, Provider<ResourceProvider> resourceProvider, Provider<AuthenticationManager> authenticationManagerProvider, Provider<AtHomeGuestData> atHomeGuestDataProvider) {
        return new AtHomeMoreFragmentModule_ProvideMoreDataManagerFactory(module, atHomeConfigPreferenceProvider, resourceProvider, authenticationManagerProvider, atHomeGuestDataProvider);
    }

    public static MoreDataManager provideMoreDataManager(AtHomeMoreFragmentModule instance, AtHomeConfigPreference atHomeConfigPreference, ResourceProvider resourceProvider, AuthenticationManager authenticationManager, AtHomeGuestData atHomeGuestData) {
        return (MoreDataManager) Preconditions.checkNotNullFromProvides(instance.provideMoreDataManager(atHomeConfigPreference, resourceProvider, authenticationManager, atHomeGuestData));
    }
}
