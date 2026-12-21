package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class HawkeyeMbpUpdateContentRepository_Factory implements Factory<HawkeyeMbpUpdateContentRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private HawkeyeMbpUpdateContentRepository_Factory(Provider<AssemblyServiceApiClient> provider) {
        this.assemblyServiceApiClientProvider = provider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public HawkeyeMbpUpdateContentRepository m965get() {
        return newInstance((AssemblyServiceApiClient) this.assemblyServiceApiClientProvider.get());
    }

    public static HawkeyeMbpUpdateContentRepository_Factory create(Provider<AssemblyServiceApiClient> provider) {
        return new HawkeyeMbpUpdateContentRepository_Factory(provider);
    }

    public static HawkeyeMbpUpdateContentRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new HawkeyeMbpUpdateContentRepository(assemblyServiceApiClient);
    }
}
