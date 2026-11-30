package com.disney.wdpro.ma.das.services.di;

import com.disney.wdpro.commons.n;
import com.disney.wdpro.ma.services.di.MAHeaderProvider;
import com.disney.wdpro.ma_auth.DisneyMagicAccessAuthProvider;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class FdsServicesModule_ProvideMAHeaderProvider$ma_das_services_releaseFactory implements e<MAHeaderProvider> {
    private final j<DisneyMagicAccessAuthProvider> guestSwidProvider;
    private final FdsServicesModule module;
    private final j<n> parkAppConfigurationProvider;

    private FdsServicesModule_ProvideMAHeaderProvider$ma_das_services_releaseFactory(FdsServicesModule fdsServicesModule, j<DisneyMagicAccessAuthProvider> jVar, j<n> jVar2) {
        this.module = fdsServicesModule;
        this.guestSwidProvider = jVar;
        this.parkAppConfigurationProvider = jVar2;
    }

    public static FdsServicesModule_ProvideMAHeaderProvider$ma_das_services_releaseFactory create(FdsServicesModule fdsServicesModule, j<DisneyMagicAccessAuthProvider> jVar, j<n> jVar2) {
        return new FdsServicesModule_ProvideMAHeaderProvider$ma_das_services_releaseFactory(fdsServicesModule, jVar, jVar2);
    }

    public static MAHeaderProvider provideMAHeaderProvider$ma_das_services_release(FdsServicesModule fdsServicesModule, DisneyMagicAccessAuthProvider disneyMagicAccessAuthProvider, n nVar) {
        return (MAHeaderProvider) i.e(fdsServicesModule.provideMAHeaderProvider$ma_das_services_release(disneyMagicAccessAuthProvider, nVar));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAHeaderProvider m22get() {
        return provideMAHeaderProvider$ma_das_services_release(this.module, (DisneyMagicAccessAuthProvider) this.guestSwidProvider.get(), (n) this.parkAppConfigurationProvider.get());
    }
}
