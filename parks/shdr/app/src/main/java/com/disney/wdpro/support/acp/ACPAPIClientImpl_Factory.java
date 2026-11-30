package com.disney.wdpro.support.acp;

import android.content.Context;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.disney.wdpro.support.persistence.PersistenceManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ACPAPIClientImpl_Factory implements Factory {
    private final Provider<ACPEnvironment> acpEnvironmentProvider;
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<OAuthApiClient> httpApiClientProvider;
    private final Provider<PersistenceManager> persistenceManagerProvider;
    private final Provider<Vendomatic> vendomaticProvider;

    public ACPAPIClientImpl_Factory(Provider<OAuthApiClient> provider, Provider<PersistenceManager> provider2, Provider<ACPEnvironment> provider3, Provider<Context> provider4, Provider<Vendomatic> provider5, Provider<ACPUtils> provider6) {
        this.httpApiClientProvider = provider;
        this.persistenceManagerProvider = provider2;
        this.acpEnvironmentProvider = provider3;
        this.contextProvider = provider4;
        this.vendomaticProvider = provider5;
        this.acpUtilsProvider = provider6;
    }

    public static ACPAPIClientImpl_Factory create(Provider<OAuthApiClient> provider, Provider<PersistenceManager> provider2, Provider<ACPEnvironment> provider3, Provider<Context> provider4, Provider<Vendomatic> provider5, Provider<ACPUtils> provider6) {
        return new ACPAPIClientImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6);
    }

    public static ACPAPIClientImpl newACPAPIClientImpl(OAuthApiClient oAuthApiClient, PersistenceManager persistenceManager, ACPEnvironment aCPEnvironment, Context context, Vendomatic vendomatic, ACPUtils aCPUtils) {
        return new ACPAPIClientImpl(oAuthApiClient, persistenceManager, aCPEnvironment, context, vendomatic, aCPUtils);
    }

    public static ACPAPIClientImpl provideInstance(Provider<OAuthApiClient> provider, Provider<PersistenceManager> provider2, Provider<ACPEnvironment> provider3, Provider<Context> provider4, Provider<Vendomatic> provider5, Provider<ACPUtils> provider6) {
        return new ACPAPIClientImpl(provider.get(), provider2.get(), provider3.get(), provider4.get(), provider5.get(), provider6.get());
    }

    @Override // javax.inject.Provider
    public ACPAPIClientImpl get() {
        return provideInstance(this.httpApiClientProvider, this.persistenceManagerProvider, this.acpEnvironmentProvider, this.contextProvider, this.vendomaticProvider, this.acpUtilsProvider);
    }
}
