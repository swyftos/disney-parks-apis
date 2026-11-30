package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update;

import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class HawkeyeMbpUpdateContentRepository_Factory implements Factory<HawkeyeMbpUpdateContentRepository> {
    private final Provider<AssemblyServiceApiClient> assemblyServiceApiClientProvider;

    private HawkeyeMbpUpdateContentRepository_Factory(Provider<AssemblyServiceApiClient> provider) {
        this.assemblyServiceApiClientProvider = provider;
    }

    @Override // javax.inject.Provider
    public HawkeyeMbpUpdateContentRepository get() {
        return newInstance(this.assemblyServiceApiClientProvider.get());
    }

    public static HawkeyeMbpUpdateContentRepository_Factory create(Provider<AssemblyServiceApiClient> provider) {
        return new HawkeyeMbpUpdateContentRepository_Factory(provider);
    }

    public static HawkeyeMbpUpdateContentRepository newInstance(AssemblyServiceApiClient assemblyServiceApiClient) {
        return new HawkeyeMbpUpdateContentRepository(assemblyServiceApiClient);
    }
}
