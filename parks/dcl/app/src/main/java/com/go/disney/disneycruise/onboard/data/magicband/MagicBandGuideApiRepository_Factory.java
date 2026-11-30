package com.go.disney.disneycruise.onboard.data.magicband;

import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class MagicBandGuideApiRepository_Factory implements Factory<MagicBandGuideApiRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<UnauthorizedHelper> unauthorizedHelperProvider;

    private MagicBandGuideApiRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<UnauthorizedHelper> unauthorizedHelperProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.unauthorizedHelperProvider = unauthorizedHelperProvider;
    }

    @Override // javax.inject.Provider
    public MagicBandGuideApiRepository get() {
        return newInstance(this.assemblyServiceApiClientProvider.get(), this.unauthorizedHelperProvider.get());
    }

    public static MagicBandGuideApiRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<UnauthorizedHelper> unauthorizedHelperProvider) {
        return new MagicBandGuideApiRepository_Factory(assemblyServiceApiClientProvider, unauthorizedHelperProvider);
    }

    public static MagicBandGuideApiRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, UnauthorizedHelper unauthorizedHelper) {
        return new MagicBandGuideApiRepository(assemblyServiceApiClient, unauthorizedHelper);
    }
}
