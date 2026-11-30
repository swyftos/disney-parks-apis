package com.disney.wdpro.park.manager;

import android.content.Context;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.persistence.PersistenceManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HarmonyResourceDownloaderImpl_Factory implements Factory {
    private final Provider<ACPUtils> acpUtilsProvider;
    private final Provider<Context> contextProvider;
    private final Provider<PersistenceManager> persistenceManagerProvider;

    public HarmonyResourceDownloaderImpl_Factory(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<PersistenceManager> provider3) {
        this.contextProvider = provider;
        this.acpUtilsProvider = provider2;
        this.persistenceManagerProvider = provider3;
    }

    public static HarmonyResourceDownloaderImpl_Factory create(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<PersistenceManager> provider3) {
        return new HarmonyResourceDownloaderImpl_Factory(provider, provider2, provider3);
    }

    public static HarmonyResourceDownloaderImpl newHarmonyResourceDownloaderImpl(Context context, ACPUtils aCPUtils, PersistenceManager persistenceManager) {
        return new HarmonyResourceDownloaderImpl(context, aCPUtils, persistenceManager);
    }

    public static HarmonyResourceDownloaderImpl provideInstance(Provider<Context> provider, Provider<ACPUtils> provider2, Provider<PersistenceManager> provider3) {
        return new HarmonyResourceDownloaderImpl(provider.get(), provider2.get(), provider3.get());
    }

    @Override // javax.inject.Provider
    public HarmonyResourceDownloaderImpl get() {
        return provideInstance(this.contextProvider, this.acpUtilsProvider, this.persistenceManagerProvider);
    }
}
