package com.go.disney.disneycruise.di;

import android.content.Context;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.util.DebugProxyInstaller;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustProfileSyncDelegateHolder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class DclCommonsModule_ProvideOneTrustHelperFactory implements Factory<OneTrustHelper> {
    private final Provider<Context> contextProvider;
    private final Provider<DebugProxyInstaller> debugProxyInstallerProvider;
    private final DclCommonsModule module;
    private final Provider<ParkAppConfiguration> parkAppConfigurationProvider;
    private final Provider<OneTrustProfileSyncDelegateHolder> profileSyncDelegateHolderProvider;

    private DclCommonsModule_ProvideOneTrustHelperFactory(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<ParkAppConfiguration> provider2, Provider<DebugProxyInstaller> provider3, Provider<OneTrustProfileSyncDelegateHolder> provider4) {
        this.module = dclCommonsModule;
        this.contextProvider = provider;
        this.parkAppConfigurationProvider = provider2;
        this.debugProxyInstallerProvider = provider3;
        this.profileSyncDelegateHolderProvider = provider4;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OneTrustHelper m1084get() {
        return provideOneTrustHelper(this.module, (Context) this.contextProvider.get(), (ParkAppConfiguration) this.parkAppConfigurationProvider.get(), (DebugProxyInstaller) this.debugProxyInstallerProvider.get(), (OneTrustProfileSyncDelegateHolder) this.profileSyncDelegateHolderProvider.get());
    }

    public static DclCommonsModule_ProvideOneTrustHelperFactory create(DclCommonsModule dclCommonsModule, Provider<Context> provider, Provider<ParkAppConfiguration> provider2, Provider<DebugProxyInstaller> provider3, Provider<OneTrustProfileSyncDelegateHolder> provider4) {
        return new DclCommonsModule_ProvideOneTrustHelperFactory(dclCommonsModule, provider, provider2, provider3, provider4);
    }

    public static OneTrustHelper provideOneTrustHelper(DclCommonsModule dclCommonsModule, Context context, ParkAppConfiguration parkAppConfiguration, DebugProxyInstaller debugProxyInstaller, OneTrustProfileSyncDelegateHolder oneTrustProfileSyncDelegateHolder) {
        return (OneTrustHelper) Preconditions.checkNotNullFromProvides(dclCommonsModule.provideOneTrustHelper(context, parkAppConfiguration, debugProxyInstaller, oneTrustProfileSyncDelegateHolder));
    }
}
