package com.disney.wdpro.support.acp;

import com.disney.wdpro.support.dataservice.ACPEnvironment;
import com.disney.wdpro.support.persistence.PersistenceManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class ACPUtils_Factory implements Factory {
    private final Provider<ACPEnvironment> environmentProvider;
    private final Provider<PersistenceManager> persistenceManagerProvider;

    public ACPUtils_Factory(Provider<PersistenceManager> provider, Provider<ACPEnvironment> provider2) {
        this.persistenceManagerProvider = provider;
        this.environmentProvider = provider2;
    }

    public static ACPUtils_Factory create(Provider<PersistenceManager> provider, Provider<ACPEnvironment> provider2) {
        return new ACPUtils_Factory(provider, provider2);
    }

    public static ACPUtils newACPUtils(PersistenceManager persistenceManager, ACPEnvironment aCPEnvironment) {
        return new ACPUtils(persistenceManager, aCPEnvironment);
    }

    public static ACPUtils provideInstance(Provider<PersistenceManager> provider, Provider<ACPEnvironment> provider2) {
        return new ACPUtils(provider.get(), provider2.get());
    }

    @Override // javax.inject.Provider
    public ACPUtils get() {
        return provideInstance(this.persistenceManagerProvider, this.environmentProvider);
    }
}
