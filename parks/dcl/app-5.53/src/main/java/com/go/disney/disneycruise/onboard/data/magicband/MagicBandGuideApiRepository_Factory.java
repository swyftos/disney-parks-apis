package com.go.disney.disneycruise.onboard.data.magicband;

import com.go.disney.disneycruise.network.UnauthorizedHelper;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class MagicBandGuideApiRepository_Factory implements Factory<MagicBandGuideApiRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;
    private final Provider<UnauthorizedHelper> unauthorizedHelperProvider;

    private MagicBandGuideApiRepository_Factory(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<UnauthorizedHelper> unauthorizedHelperProvider) {
        this.assemblyServiceApiClientProvider = assemblyServiceApiClientProvider;
        this.unauthorizedHelperProvider = unauthorizedHelperProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MagicBandGuideApiRepository m1351get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get(), (UnauthorizedHelper) this.unauthorizedHelperProvider.get());
    }

    public static MagicBandGuideApiRepository_Factory create(Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider, Provider<UnauthorizedHelper> unauthorizedHelperProvider) {
        return new MagicBandGuideApiRepository_Factory(assemblyServiceApiClientProvider, unauthorizedHelperProvider);
    }

    public static MagicBandGuideApiRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient, UnauthorizedHelper unauthorizedHelper) {
        return new MagicBandGuideApiRepository(assemblyServiceApiClient, unauthorizedHelper);
    }
}
